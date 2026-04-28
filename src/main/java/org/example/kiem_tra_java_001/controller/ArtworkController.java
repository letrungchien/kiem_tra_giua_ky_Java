package org.example.kiem_tra_java_001.controller;

import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import org.example.kiem_tra_java_001.dto.ArtworkDTO;
import org.example.kiem_tra_java_001.model.Artwork;
import org.example.kiem_tra_java_001.repository.IArtworkRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping
public class ArtworkController {
    private final IArtworkRepository repo;

    public ArtworkController(IArtworkRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public String home(Model model){
        model.addAttribute("artworks",repo.findAll());
        return "home";
    }

    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("artwork",new ArtworkDTO());
        return "add";
    }
   @PostMapping("/handleAdd")
    public String handleAdd(
           @Valid@ModelAttribute(name = "artwork") ArtworkDTO artworkDTO, BindingResult result ,Model model
           ){
        if (result.hasErrors()){
            return "add";
        }
       Artwork artwork=new Artwork();
               artwork.setTitle(artworkDTO.getTitle());
               artwork.setArtist(artworkDTO.getArtist());
               artwork.setDate(artworkDTO.getDate());

    repo.save(artwork);
        return "redirect:/";
   }

 @GetMapping("/edit/{id}")
    public String edit(Model model, @PathVariable Long id){
     Optional<Artwork> optional =repo.findById(id);
     if (optional.isEmpty()){
         return "redirect:/";
     }
     model.addAttribute("artwork",optional.get());
     return "edit";
 }


 @PostMapping("/handleEdit")
    public String handleEdit(
            @RequestParam Long id,
            @Valid @ModelAttribute("artwork") ArtworkDTO dto,BindingResult result
 ){
        if (result.hasErrors()){
            return "edit";
        }
        Artwork artwork =repo.findById(id).orElse(null);
        if (artwork==null){
            return "redirect:/";
        }
        artwork.setTitle(dto.getTitle());
        artwork.setArtist(dto.getArtist());
        artwork.setDate(dto.getDate());
        repo.save(artwork);
        return "redirect:/";
 }
 @GetMapping("/delete/{id}")
    public String delete(
            @PathVariable(name = "id") Long id
 ){
        repo.deleteById(id);
        return "redirect:/";
 }
}
