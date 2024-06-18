package day38_backend.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.client.builder.AwsClientBuilder.EndpointConfiguration;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;

@Configuration
public class S3Config {
    
    @Value("${spaces.key.secret}")
    private String S3SecretKey;

    @Value("${spaces.key.access}")
    private String S3AccessKey;


    // https://day38.sgp1.digitaloceanspaces.com

    @Bean
   public AmazonS3 createS3Client() {
      BasicAWSCredentials cred = new BasicAWSCredentials(S3AccessKey, S3SecretKey);

      EndpointConfiguration endpoint = new EndpointConfiguration(
         "sgp1.digitaloceanspaces.com", "sgp1");

      return AmazonS3ClientBuilder.standard()
         .withEndpointConfiguration(endpoint)
         .withCredentials(new AWSStaticCredentialsProvider(cred))
         .build();
   }
}
