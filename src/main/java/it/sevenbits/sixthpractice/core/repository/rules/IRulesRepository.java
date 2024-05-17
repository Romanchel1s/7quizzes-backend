package it.sevenbits.sixthpractice.core.repository.rules;

import it.sevenbits.sixthpractice.core.model.rules.GetRules;

/**
 * Repository interface for managing rules.
 */
public interface IRulesRepository {

    /**
     * Retrieves the rules.
     *
     * @return GetRules object containing the rules.
     */
    GetRules getRules();
}
