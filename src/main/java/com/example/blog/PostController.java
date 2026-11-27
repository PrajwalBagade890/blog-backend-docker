package com.example.blog;
import java.util.*;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
@RestController
@RequestMapping("/api/posts")
public class PostController {
 private final Map<Long,Post> posts = new ConcurrentSkipListMap<>();
 private final AtomicLong ids = new AtomicLong();
 public PostController(){ create(new Post(null,"Welcome","My first blog post")); }
 @GetMapping public Collection<Post> all(){return posts.values();}
 @GetMapping("/{id}") public Post get(@PathVariable long id){Post p=posts.get(id); if(p==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND); return p;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Post create(@RequestBody Post p){validate(p); p.id=ids.incrementAndGet(); posts.put(p.id,p); return p;}
 @PutMapping("/{id}") public Post update(@PathVariable long id,@RequestBody Post p){validate(p); p.id=id; if(posts.replace(id,p)==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND); return p;}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id){if(posts.remove(id)==null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);}
 private void validate(Post p){if(p.title==null || p.title.isBlank() || p.content==null || p.content.isBlank()) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Title and content required");}
 public static class Post {public Long id; public String title; public String content; public Post(){} public Post(Long id,String title,String content){this.id=id;this.title=title;this.content=content;}}
}
