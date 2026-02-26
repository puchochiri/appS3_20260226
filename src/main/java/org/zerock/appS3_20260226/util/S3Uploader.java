package org.zerock.appS3_20260226.util;

import io.awspring.cloud.s3.S3Template;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.*;

@Component
@RequiredArgsConstructor
@Log4j2
public class S3Uploader {
    private final S3Template s3Template;

    @Value("${cloud.aws.s3.bucket}")
    private String bucket;

    // fileupload to s3
    public String upload(String filePath) throws RuntimeException {
        File targetFile = new File(filePath);

        String uploadImageUrl = putS3(targetFile,targetFile.getName()); // upload to S3

        removeOriginalFile(targetFile);

        return uploadImageUrl;

    }

    // upload to S3
    private String putS3(File uploadFile, String fileName) throws RuntimeException {
  /*      amazonS3Client.putObject(new PutObjectRequest(bucket,fileName,uploadFile)
                .withCannedAcl(CannedAccessControlList.publicRead));
        return amazonS3Client.getUrl(bucket, fileName).toString();*/

        try (FileInputStream inputStream = new FileInputStream(uploadFile)) {
            var s3Resource = s3Template.upload(bucket,fileName,inputStream);
            log.info("S3 Upload complete: {}", s3Resource.getURL());
            return s3Resource.getURL().toString();

        } catch (Exception e) {
            log.error("S3 Upload Error: {}", e.getMessage());
            throw new RuntimeException(e);
        }

    }

    //after s3 upload delete original file
    private void removeOriginalFile(File targetFile){
        if(targetFile.exists() && targetFile.delete()){
            log.info("original file delete complete");

        } else {
            log.info("delete file fail or there is no file");
        }

    }

    // delete s3 file
    public void removeS3File(String fileName) {
        /*final DeleteObjectRequest deleteObjectRequest = new
                DeleteObjectRequest(bucket, fileName);
        amazonS3Client.deleteObject(deleteObjectRequest);*/

        log.info("try deleting s3 file : {}", fileName);
        s3Template.deleteObject(bucket,fileName);
    }


}
