package org.acme.ch05;

import com.github.tjake.jlama.model.AbstractModel;
import com.github.tjake.jlama.model.ModelSupport;
import com.github.tjake.jlama.model.functions.Generator;
import com.github.tjake.jlama.safetensors.DType;
import com.github.tjake.jlama.safetensors.prompt.PromptContext;

import java.io.File;
import java.net.URL;
import java.nio.file.Path;
import java.util.UUID;

public class JLama {

    public static void main(String[] args) {
        try {
            whatIsJDKPrompt();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void whatIsJDKPrompt() throws Exception {
        // String model = "tjake/Llama-3.2-1B-Instruct-JQ4";

        String prompt = "What is a Java Development Kit?";

        String workDir = "models";
        //get the source by ResourceUtils to see if it could parse the file path correctly
        //ResourceUtils.getFile(workDir).deleteOnExit();

        String workDir2 = "./modelss";
        URL resourceURL = JLama.class.getClassLoader().getResource(workDir);
        //URI resourceURI=resourceURL.toURI();
        // Path classPath=Paths.get(resourceURL.toURI());
        //get the full path of workDir when the project is under classpath
        Path classPath= ResourceFolderLoader.extractResourceFolderToTemp(workDir);

        //File modelPath = new File(workDir2);
        //String classPath = resourceURL.toString();
        String classPathsub= resourceURL.getPath();
        String pathSeparator=System.getProperty("path.separator");
        //Path modelPathCon= Paths.get(classPath.toString(),workDir);
        //Path modelPathCon=classPath;
        //File modelPath=new File(modelPathCon.toString());
        File modelPath=new File(resourceURL.getFile());
        /**
        // 如果目录不存在，则尝试创建
        if (!modelPath.exists()) {
            boolean created = modelPath.mkdirs(); // mkdirs() 会创建所有必要的父目录
            if (!created) {
                System.err.println("错误: 无法创建模型目录: " + modelPath.getAbsolutePath());
                return;
            } else {
                System.out.println("已自动创建目录: " + modelPath.getAbsolutePath());
                // 注意：此时目录是空的，你仍然需要把模型文件放进去
            }
        }

        // 再次验证是否为目录
        if (!modelPath.isDirectory()) {
            System.err.println("错误: 路径存在但不是目录: " + modelPath.getAbsolutePath());
            return;
        }

        System.out.println("目录验证通过: " + modelPath.getAbsolutePath());

         */
        // File modelPath = new Downloader(workDir, model).huggingFaceModel();
        // File modelPath = new File(workDir);
        // 验证目录是否存在
        if (!modelPath.exists() || !modelPath.isDirectory()) {
            System.err.println("错误: 模型目录不存在或路径无效: " + modelPath);
            return;
        }
        // SafetensorsModel m = SafetensorsModel.load(modelPath);
        AbstractModel m = ModelSupport.loadModel(modelPath, DType.F32, DType.I8);

        PromptContext ctx;
        if (m.promptSupport().isPresent()) {
            ctx = m.promptSupport()
                    .get()
                    .builder()
                    .addSystemMessage("You are a helpful chatbot who writes short responses.")
                    .addUserMessage(prompt)
                    .build();
        } else {
            ctx = PromptContext.of(prompt);
        }

        System.out.println("Prompt: " + ctx.getPrompt() + "\n");
        Generator.Response r = m.generate(UUID.randomUUID(),
                ctx, 0.0f, 256, (s, f) -> {
                });
        System.out.println(r.responseText);
    }
}
