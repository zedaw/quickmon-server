package be.fgov.caamihziv.services.quickmon.domain.proxy;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.util.Arrays;

import static org.apache.commons.lang3.StringUtils.isBlank;

public final class ProxyHelper {
  private static final Log LOGGER = LogFactory.getLog(ProxyHelper.class);

  private ProxyHelper() {
    //no need to instantiate
  }

  public static boolean isProxyRequired(URL targetUrl) {
    if (targetUrl == null) {
      return false;
    }
    if ("http".equals(targetUrl.getProtocol())) {
      final String httpProxyProperty = getSystemEnvOrProperty("http_proxy");
      if (httpProxyProperty == null) {
        return false;
      }
    } else if ("https".equals(targetUrl.getProtocol())) {
      final String httpsProxyProperty = getSystemEnvOrProperty("https_proxy");
      if (httpsProxyProperty == null) {
        return false;
      }
    } else {
      // improve with other protocol check
      return false;
    }

    final String noProxyProperty = getSystemEnvOrProperty("no_proxy");
    if (noProxyProperty == null) {
      LOGGER.debug("Proxy Required for " + targetUrl);
      return true;
    } else {
      boolean bypassProxy = Arrays.stream(noProxyProperty.split(",")).map(String::trim).anyMatch(targetUrl.getHost()::contains);
      if (!bypassProxy) {
        LOGGER.debug("Proxy Required for " + targetUrl);
      }
      return !bypassProxy;
    }
  }

  private static String getSystemEnvOrProperty(String key) {
    final String valueEnv = System.getenv(key);
      return valueEnv == null ? System.getProperty(key) : valueEnv;
  }

  public static Proxy getProxy(String protocol) throws MalformedURLException {
    String proxyProp;
    if (isBlank(protocol)) {
      return null;
    } else if ("https".equals(protocol)) {
      proxyProp = getSystemEnvOrProperty("https_proxy");
    } else {
      proxyProp = getSystemEnvOrProperty("http_proxy");
    }

    if (isBlank(proxyProp)) {
      return null;
    }

    URL proxyUrl = new URL(proxyProp);
    LOGGER.debug("System Proxy in use: " + proxyUrl.getHost() + ":" + proxyUrl.getPort());
    return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(proxyUrl.getHost(), proxyUrl.getPort()));
  }
}
