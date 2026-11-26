package org.acme.ch05;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class ResourceFolderLoader {

    /**
     * 将 classpath 下的资源文件夹解压到临时目录，并返回临时目录的 Path
     */
    public static Path extractResourceFolderToTemp(String resourceFolderPath) throws Exception {
        // 1. 创建临时目录
        Path tempDir = Files.createTempDirectory("model_");
        tempDir.toFile().deleteOnExit(); // JVM 退出时删除

        // 2. 获取 ClassLoader
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();


        // 3. 尝试获取资源 URL (用于判断是文件系统还是 JAR)
        URL resourceUrl = classLoader.getResource(resourceFolderPath);
        if (resourceUrl == null) {
            throw new FileNotFoundException("资源文件夹未找到: " + resourceFolderPath);
        }

        // 4. 根据协议处理
        if ("jar".equals(resourceUrl.getProtocol())) {
            // --- JAR 包环境 ---
            String jarPath = resourceUrl.getPath().substring(5, resourceUrl.getPath().indexOf("!"));
            try (JarFile jarFile = new JarFile(URLDecoder.decode(jarPath, "UTF-8"))) {
                Enumeration<JarEntry> entries = jarFile.entries();
                while (entries.hasMoreElements()) {
                    JarEntry entry = entries.nextElement();
                    String name = entry.getName();

                    // 筛选属于目标文件夹的文件
                    if (name.startsWith(resourceFolderPath) && !entry.isDirectory()) {
                        // 计算相对路径
                        String relativePath = name.substring(resourceFolderPath.length());
                        Path targetPath = tempDir.resolve(relativePath);

                        // 创建父目录
                        Files.createDirectories(targetPath.getParent());

                        // 复制文件内容
                        try (InputStream is = jarFile.getInputStream(entry)) {
                            Files.copy(is, targetPath, StandardCopyOption.REPLACE_EXISTING);
                        }
                    }
                }
            }
        } else {
            // --- IDE/文件系统环境 ---
            Path sourcePath = Paths.get(resourceUrl.toURI());
//            Files.walk(sourcePath)
//                    .filter(Files::isRegularFile)
//                    .forEach(source -> {
//                        try {
//                            Path relative = sourcePath.relativize(source);
//                            Path target = tempDir.resolve(relative.toString());
//                            Files.createDirectories(target.getParent());
//                            Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
//                        } catch (IOException e) {
//                            throw new UncheckedIOException(e);
//                        }
//                    });
            return sourcePath;
        }

        return tempDir;
    }
}
