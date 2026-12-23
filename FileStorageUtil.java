package supermarket.util;

import java.io.*; import java.nio.file.*; import java.util.*;
public class FileStorageUtil {
    public static List<String> readLines(String file){try{Path p=Paths.get(file);if(!Files.exists(p))return new ArrayList<>();return Files.readAllLines(p);}catch(IOException e){throw new RuntimeException("Could not read "+file+": "+e.getMessage(),e);}}
    public static void writeLines(String file,List<String> lines){try{Path p=Paths.get(file);if(p.getParent()!=null)Files.createDirectories(p.getParent());Files.write(p,lines);}catch(IOException e){throw new RuntimeException("Could not write "+file+": "+e.getMessage(),e);}}
    public static void appendLine(String file,String line){List<String> lines=readLines(file);lines.add(line);writeLines(file,lines);}
}
