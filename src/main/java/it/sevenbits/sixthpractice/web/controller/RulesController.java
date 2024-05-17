package it.sevenbits.sixthpractice.web.controller;

import it.sevenbits.sixthpractice.core.model.rules.GetRules;
import it.sevenbits.sixthpractice.core.repository.rules.IRulesRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller class for managing rules.
 */
@RestController
@RequestMapping("/rules")
public class RulesController {
    private IRulesRepository rulesRepository;

    /**
     * Constructs a new RulesController with the specified IRulesRepository.
     *
     * @param rulesRepository The IRulesRepository for accessing rules data.
     */
    public RulesController(final IRulesRepository rulesRepository) {
        this.rulesRepository = rulesRepository;
    }

    /**
     * Endpoint to retrieve the rules.
     *
     * @return ResponseEntity containing the rules.
     */
    @GetMapping
    public ResponseEntity<GetRules> getRules() {
        return ResponseEntity.ok().body(new GetRules(rulesRepository.getRules().getRules()));
    }
}
