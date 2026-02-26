package org.zerock.appS3_20260226.util;

import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@Log4j2
public class S3UploaderTest {
  @Autowired
  private S3Uploader s3Uploader;

  @Test
  void testUpload() {
    log.info("--- start s3upload test ----");
    String path = "C:\\upload\\temp\\test.jpg";
    String url = s3Uploader.upload(path);
    log.info("result url of upload: " + url);
  }

  @Test
  public void testRemove() {
    try {
      s3Uploader.removeS3File("test.jpg");
    } catch (Exception e) {
      log.error(e.getMessage());
    }
  }



}
