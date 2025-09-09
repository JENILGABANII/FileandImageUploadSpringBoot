package com.api.book.FileUpload.FileUploadSpringboot.Hepler;

import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Component
public class FileUploadHelper {
    private final String UPLOAD_DIR = "uploads";

    public FileUploadHelper() {
        File dir = new File(UPLOAD_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public boolean uploadFile(MultipartFile file) {
        boolean flag = false;
        try {
            /* //THIS METHOD ID IO METHOD..

            InputStream inputStream = file.getInputStream();
            byte data[] = new byte[inputStream.available()];
            inputStream.read(data);

            //WRITE

            FileOutputStream fos = new FileOutputStream(UPLOAD_DIR + "\\" + file.getOriginalFilename());
            fos.write(data);
            fos.flush();
            fos.close();
            flag = true;*/

            //THIS METHOD IS NEW METHOD..

            Files.copy(file.getInputStream(), Paths.get(UPLOAD_DIR + File.separator + file.getOriginalFilename()), StandardCopyOption.REPLACE_EXISTING);

            flag = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return flag;
    }
}