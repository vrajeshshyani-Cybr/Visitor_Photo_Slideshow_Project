package com.visitormoments;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/api/photos")
@CrossOrigin(origins="*")
public class PhotoController {
 private final List<Map<String,Object>> photos = new CopyOnWriteArrayList<>();
 private final Path uploadDir=Paths.get("uploads").toAbsolutePath().normalize();
 public PhotoController() throws IOException { Files.createDirectories(uploadDir); }
 @PostMapping(consumes=MediaType.MULTIPART_FORM_DATA_VALUE)
 public Map<String,Object> upload(@RequestParam String name,@RequestParam String phone,@RequestParam boolean consent,@RequestParam("files") List<MultipartFile> files) throws IOException {
  if(!consent) throw new IllegalArgumentException("Visitor consent is required");
  if(name.isBlank() || !phone.matches("[0-9]{10}")) throw new IllegalArgumentException("Valid name and 10-digit phone required");
  if(files.isEmpty()) throw new IllegalArgumentException("Select at least one photo");
  List<Map<String,Object>> added=new ArrayList<>();
  for(MultipartFile file:files){
   String type=Objects.toString(file.getContentType(),"");
   if(!List.of("image/jpeg","image/png","image/webp").contains(type)) throw new IllegalArgumentException("Only JPG, PNG and WEBP are allowed");
   if(file.getSize()>5*1024*1024) throw new IllegalArgumentException("Each image must be 5 MB or smaller");
   String ext=switch(type){case "image/jpeg"->".jpg";case "image/png"->".png";default->".webp";};
   String id=UUID.randomUUID().toString();Path target=uploadDir.resolve(id+ext).normalize();
   if(!target.getParent().equals(uploadDir)) throw new IllegalArgumentException("Invalid filename");
   file.transferTo(target);
   Map<String,Object> p=new LinkedHashMap<>();p.put("id",id);p.put("name",name);p.put("phone",phone);p.put("fileName",target.getFileName().toString());p.put("uploadedAt",Instant.now().toString());p.put("consent",true);photos.add(p);added.add(p);
  }
  return Map.of("message","Photos uploaded","photos",added);
 }
 @GetMapping public List<Map<String,Object>> all(){return List.copyOf(photos);}
 @DeleteMapping("/{id}") public Map<String,String> delete(@PathVariable String id) throws IOException {
  boolean found=photos.removeIf(p->p.get("id").equals(id));if(!found)throw new NoSuchElementException("Photo not found");
  return Map.of("message","Photo removed");
 }
}