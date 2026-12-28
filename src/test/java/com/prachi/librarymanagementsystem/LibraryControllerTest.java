
package com.prachi.librarymanagementsystem;

import com.prachi.librarymanagementsystem.controller.LibraryController;
import com.prachi.librarymanagementsystem.service.LibraryService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;


import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@WebMvcTest(LibraryController.class)
class LibraryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private LibraryService libraryService;


    // 1. Valid search title
    @Test
    void shouldReturnSuccessWhenTitleIsValid() throws Exception {

        when(libraryService.searchItemsByTitle("java"))
                .thenReturn(List.of());

        mockMvc.perform(get("/api/library/search")
                        .param("title", "java"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }


    // 2. Empty search title
    @Test
    void shouldReturnBadRequestWhenTitleIsEmpty() throws Exception {

        mockMvc.perform(get("/api/library/search")
                        .param("title", ""))
                .andExpect(status().isBadRequest());
    }


    // 3. Whitespace-only search title
    @Test
    void shouldReturnBadRequestWhenTitleContainsOnlySpaces() throws Exception {

        mockMvc.perform(get("/api/library/search")
                        .param("title", "   "))
                .andExpect(status().isBadRequest());
    }


    // 4. Title exceeding 100 characters
    @Test
    void shouldReturnBadRequestWhenTitleExceeds100Characters() throws Exception {

        String longTitle = "a".repeat(101);

        mockMvc.perform(get("/api/library/search")
                        .param("title", longTitle))
                .andExpect(status().isBadRequest());
    }


    // 5. Missing search title
    @Test
    void shouldReturnBadRequestWhenTitleIsMissing() throws Exception {

        mockMvc.perform(get("/api/library/search"))
                .andExpect(status().isBadRequest());
    }


    // 6. Invalid ID type
    @Test
    void shouldReturnBadRequestWhenIdIsNotANumber() throws Exception {

        mockMvc.perform(get("/api/library/items/abc"))
                .andExpect(status().isBadRequest());
    }


    // 7. Extremely large ID
    @Test
    void shouldReturnBadRequestWhenIdExceedsIntegerRange() throws Exception {

        mockMvc.perform(get("/api/library/items/999999999999999999999"))
                .andExpect(status().isBadRequest());
    }
}
