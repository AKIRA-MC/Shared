package fr.akiramc.shared.util.pomf;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import fr.akiramc.shared.API;
import lombok.SneakyThrows;
import lombok.experimental.UtilityClass;
import okhttp3.*;
import org.jetbrains.annotations.Nullable;

import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.time.Duration;
import java.util.UUID;

@UtilityClass
public class Pomf {
    private static final Gson GSON = new GsonBuilder().serializeNulls().setPrettyPrinting().create();
    private static final String[] URLS = {
            "https://pomf.lain.la/upload.php", "https://pomf2.lain.la/upload.php"
    };
    private static final OkHttpClient CLIENT = new OkHttpClient.Builder()
            .callTimeout(Duration.ofSeconds(60))
            .connectTimeout(Duration.ofSeconds(60))
            .readTimeout(Duration.ofSeconds(60))
            .build();

    @SneakyThrows
    @Nullable
    public String upload(String url) {
        var fileToUpload = urlToFile(url);
        if (fileToUpload == null) {
            API.getLogger().warning("Failed to upload image to Pomf: File is null");
            return null;
        }


        var body = new MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart(
                        "files[]", // This is the form field name expected by most pomf instances
                        fileToUpload.getName(),
                        RequestBody.create(fileToUpload, MediaType.parse("application/octet-stream"))
                );

        String fileUrl = null;
        for (var uploadUrl : URLS) {
            var request = new Request.Builder()
                    .url(uploadUrl)
                    .post(body.build())
                    .build();

            var response = CLIENT.newCall(request).execute();

            if (!response.isSuccessful()) {
                API.getLogger().warning("Failed to upload file to Pomf: " + response.code() + " " + response.message() + " " + uploadUrl);
                response.close();
                continue;
            }

            var res = response.body().string();
            response.close();
            JsonObject json = GSON.fromJson(res, JsonObject.class);

            if (json.has("files") && !json.getAsJsonArray("files").isEmpty()) {
                JsonArray files = json.getAsJsonArray("files");
                JsonObject fileInfo = files.get(0).getAsJsonObject();
                fileUrl = fileInfo.get("url").getAsString();
                break;
            } else {
                API.getLogger().warning("Failed to upload file to Pomf: " + res + " " + uploadUrl);
            }
        }

        if (fileToUpload.exists()) {
            if (!fileToUpload.delete()) {
                API.getLogger().warning("Failed to delete temporary file: " + fileToUpload.getAbsolutePath());
                fileToUpload.deleteOnExit();
            }
        } else {
            API.getLogger().warning("Temporary file does not exist: " + fileToUpload.getAbsolutePath());
        }

        if (fileUrl == null) {
            API.getLogger().warning("Failed to upload image to Pomf: all URLs failed");
            return null;
        }

        return fileUrl;
    }

    @SneakyThrows
    private File urlToFile(String url) {
        var cleanedUrl = cleanUrl(url);
        String extension = ".tmp"; // Default extension

        var ext = cleanedUrl.substring(cleanedUrl.lastIndexOf('.'));
        if (!ext.isEmpty()) {
            extension = ext;
        }

        String tempFileName = UUID.randomUUID() + extension;
        String directoryPath = System.getProperty("java.io.tmpdir"); // or your custom path
        File directory = new File(directoryPath);
        File file = new File(directory, tempFileName);

        // Download the file
        URL fileUrl = new URL(url);
        ReadableByteChannel readableByteChannel = Channels.newChannel(fileUrl.openStream());
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        fileOutputStream.getChannel().transferFrom(readableByteChannel, 0, Long.MAX_VALUE);
        fileOutputStream.close();

        return file;
    }

    public String cleanUrl(String url) {
        if (url == null || url.isEmpty()) {
            return url;
        }

        int questionMarkIndex = url.indexOf('?');

        if (questionMarkIndex != -1) {
            return url.substring(0, questionMarkIndex);
        }

        return url;
    }


}
