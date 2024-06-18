package ibf2023.csf.day37.day37.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.client.builder.AwsClientBuilder.EndpointConfiguration;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;

@Configuration
public class AppConfig {
    

    @Value("${spaces.key.secret}")
    private String secretKey;

    @Value("${spaces.key.access}")
    private String accessKey;


    // if got multi endpoints then Bean("sgp1") and use qualifier
    @Bean
    public AmazonS3 createS3Client(){

        BasicAWSCredentials cred = new BasicAWSCredentials(accessKey, secretKey);

        // https://day37-fu.sgp1.digitaloceanspaces.com
        EndpointConfiguration endpoint = new EndpointConfiguration(
            "sgp1.digitaloceanspaces.com", "sgp1"
        );

        return AmazonS3ClientBuilder.standard()
                                    .withEndpointConfiguration(endpoint)
                                    .withCredentials(new AWSStaticCredentialsProvider(cred))
                                    .build();
    }


}
