package com.example.bookapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class BookApiTests {

    @Autowired
    private MockMvc mockMvc;

    /**
     * Test 1: Create a book via POST
     */
    @Test
    void testCreateBook() throws Exception {
        String bookJson = "{\"title\":\"Dune\",\"author\":\"Frank Herbert\"}";
        
        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(bookJson))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("Dune"))
                .andExpect(jsonPath("$.author").value("Frank Herbert"));
    }

    /**
     * Test 2: GET all books and verify the list contains created books
     */
    @Test
    void testListBooks() throws Exception {
        // Create a book first
        String bookJson = "{\"title\":\"The Hobbit\",\"author\":\"J.R.R. Tolkien\"}";
        
        mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(bookJson))
                .andExpect(status().isCreated());

        // Get all books and verify the created book is in the list
        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[?(@.title=='The Hobbit' && @.author=='J.R.R. Tolkien')]").exists());
    }

    /**
     * Test 2: Attempt to GET a book with non-existent ID and verify 404 Not Found is returned
     */
    @Test
    void testGetNonExistentBook() throws Exception {
        mockMvc.perform(get("/api/books/999"))
                .andExpect(status().isNotFound());
    }

    /**
     * Test 3: Full CRUD flow test
     * - Create book → read by ID → update book → read updated → delete book → verify 404 on subsequent GET
     */
    @Test
    void testFullCrudFlow() throws Exception {
        // Step 1: Create a book
        String createJson = "{\"title\":\"1984\",\"author\":\"George Orwell\"}";
        
        String response = mockMvc.perform(post("/api/books")
                .contentType(MediaType.APPLICATION_JSON)
                .content(createJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("1984"))
                .andExpect(jsonPath("$.author").value("George Orwell"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        // Extract the ID from the response
        Long bookId = Long.parseLong(response.split("\"id\":")[1].split(",")[0]);

        // Step 2: Read the book by ID
        mockMvc.perform(get("/api/books/" + bookId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(bookId))
                .andExpect(jsonPath("$.title").value("1984"))
                .andExpect(jsonPath("$.author").value("George Orwell"));

        // Step 3: Update the book
        String updateJson = "{\"title\":\"Animal Farm\",\"author\":\"George Orwell\"}";
        
        mockMvc.perform(put("/api/books/" + bookId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(bookId))
                .andExpect(jsonPath("$.title").value("Animal Farm"))
                .andExpect(jsonPath("$.author").value("George Orwell"));

        // Step 4: Read the updated book
        mockMvc.perform(get("/api/books/" + bookId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Animal Farm"));

        // Step 5: Delete the book
        mockMvc.perform(delete("/api/books/" + bookId))
                .andExpect(status().isNoContent());

        // Step 6: Verify 404 on subsequent GET
        mockMvc.perform(get("/api/books/" + bookId))
                .andExpect(status().isNotFound());
    }
}
