package be.fgov.caamihziv.services.quickmon.domain.samplers.x509;

import org.junit.Assert;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

/**
 * Created by gs on 07.07.17.
 */
public class X509SamplerTest {
    static {
        System.setProperty("http_proxy", "http://proxyusr.fediap.be:8080");
        System.setProperty("https_proxy", "http://proxyusr.fediap.be:8080");
    }

    @Test
    public void sample() throws Exception {
        X509Sampler sampler = new X509SamplerBuilder()
            .url("https://github.com")
            .build();

        X509CertificateDTO sample = sampler.sample();
        Assert.assertEquals("SHA384withECDSA", sample.getSigAlgName());
    }

}