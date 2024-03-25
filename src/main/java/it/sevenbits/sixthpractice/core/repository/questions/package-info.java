/**
 * This package contains classes and interfaces related to managing questions for quizzes.
 * <p>
 * The central interface in this package is {@link QuestionRepository}, which defines operations
 * for managing questions such as retrieving all questions, getting a question by ID, creating new questions,
 * and managing question scores and correct answer IDs.
 * <p>
 * Implementations of the {@link QuestionRepository} interface include {@link SimpleQuestionRepository},
 * which provides a simple in-memory storage mechanism for managing questions, along with their options,
 * correct answers, and scores.
 */
package it.sevenbits.sixthpractice.core.repository.questions;