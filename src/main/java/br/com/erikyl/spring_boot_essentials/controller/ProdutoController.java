package br.com.erikyl.spring_boot_essentials.controller;

import br.com.erikyl.spring_boot_essentials.database.model.ProdutoModel;
import br.com.erikyl.spring_boot_essentials.dto.ProdutoDto;
import br.com.erikyl.spring_boot_essentials.exception.NotFoundException;
import br.com.erikyl.spring_boot_essentials.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

//    Posso por no GetMapping o tipo de requisição que ele vai devolver com MediaType!!
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProdutoModel> findAll(){
        return produtoService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoModel createProduct(@RequestBody ProdutoDto produtoDto){
        return produtoService.createProduct(produtoDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoModel updateProduct(@PathVariable Integer id,
                               @RequestBody ProdutoDto produtoDto) throws NotFoundException {

        return produtoService.atulizarProduct(produtoDto, id);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Integer id){
        produtoService.removeProduct(id);
    }

}
