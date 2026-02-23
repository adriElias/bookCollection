# Unit Tests with JUnit

Educational Java project to learn automated unit testing with **JUnit 5** using a simple library book collection manager.

## Objective

- Implement a `BookCollection` class to manage a collection of books
- Write comprehensive **JUnit 5** unit tests to verify behavior
- Integrate JUnit using Maven or Gradle
- Practice good testing practices: coverage of happy paths, edge cases, and invariants

## Statement Summary

Create a `BookCollection` class with these features:

- Add books to the collection
- Get the full list of books (preserving insertion order)
- Get book title by position
- Insert a book at a specific position
- Remove a book by title
- Return a sorted copy of the list (alphabetical, original unchanged)

**Important constraint**: No duplicate book titles allowed

Write JUnit 5 tests covering at least:

- Collection is never null after creation
- Size increases correctly after adding books
- Books are stored and retrieved at correct positions
- Title retrieval by index works
- Insert at position updates collection properly
- Remove by title decreases size and removes correct book
- Sorted list returns books alphabetically (original unchanged)
- Duplicate titles are rejected

## Project Structure (Maven example)
```text
books/
├── pom.xml
└── src/
├── main/java/
│   └── BookCollection.java
└── test/java/
└── BookCollectionTest.java
```

## Technologies Used
```text
- Java (17+ recommended)
- JUnit 5 (Jupiter)
- Maven (or Gradle)
- Assertions: `assertEquals`, `assertTrue`, `assertThrows`, etc.
```

## How to Run Tests

```bash
# Maven
mvn test
```

## Or run directly in IDE (IntelliJ / Eclipse / VS Code)

### Example Test Snippet

```java
@Test
void shouldNotAllowDuplicateTitles() {
    Library library = new Library();
    library.addBook("1984");
    
    assertThrows(IllegalArgumentException.class, () -> {
        library.addBook("1984");
    });
    
    assertEquals(1, library.getBookCount());
}
```