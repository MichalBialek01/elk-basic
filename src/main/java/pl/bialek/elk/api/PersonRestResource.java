package pl.bialek.elk.api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.bialek.elk.search.SearchRequest;
import pl.bialek.elk.service.PersonService;
import pl.bialek.elk.service.dto.PersonDto;

import java.util.List;

@RestController
@RequestMapping("/api/person")
public class PersonRestResource {

    private final PersonService personService;

    public PersonRestResource(PersonService personService) {
        this.personService = personService;
    }


    @PostMapping
    public void save(@RequestBody final PersonDto personDto) {
        personService.save(personDto);
    }

    @PostMapping("/search")
    public List<PersonDto> search(@RequestBody final SearchRequest searchRequest) {
        return personService.search(searchRequest);
    }


}
