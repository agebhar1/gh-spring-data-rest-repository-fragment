package io.github.agebhar1.demo

import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.get
import org.testcontainers.junit.jupiter.EnabledIfDockerAvailable

@AutoConfigureMockMvc
@EnabledIfDockerAvailable
@SpringBootTest(webEnvironment = RANDOM_PORT)
class DemoApplicationTests(@param:Autowired private val mockMvc: MockMvc) {

    @Test
    @DisplayName("'GET /{repository}' should contains $._links.search")
    fun items() {
        mockMvc
                .get("/items") {
                    headers {
                        add("X-Forwarded-Host", "example.com")
                        add("X-Forwarded-Proto", "https")
                    }
                }
                .andExpect {
                    status { isOk() }
                    content {
                        json("""                            
                            {
                               "_embedded" : {
                                 "items" : [ ]
                               },
                               "_links" : {
                                 "self" : {
                                   "href" : "https://example.com/items"
                                 },
                                 "profile" : {
                                   "href" : "https://example.com/profile/items"
                                 },
                                 "search" : {
                                   "href" : "https://example.com/items/search"
                                 }
                               }
                             }
                            """.trimIndent())
                    }
                }
    }

    @Test
    @DisplayName("'GET /{repository}/search' should contains $._links.{method}")
    fun search() {
        mockMvc
                .get("/items/search") {
                    headers {
                        add("X-Forwarded-Host", "example.com")
                        add("X-Forwarded-Proto", "https")
                    }
                }
                .andExpect {
                    status { isOk() }
                    content {
                        json("""
                            {
                              "_links" : {
                                "fragment" : {
                                  "href" : "https://example.com/items/search/fragment"
                                },
                                "self" : {
                                  "href" : "https://example.com/items/search"
                                }
                              }
                            }
                            """.trimIndent())
                    }
                }
    }

    @Test
    @DisplayName("'GET /{repository}/search/{method}' should be found")
    fun fragment() {
        mockMvc
                .get("/items/search/fragment") {
                    headers {
                        add("X-Forwarded-Host", "example.com")
                        add("X-Forwarded-Proto", "https")
                    }
                }
                .andExpect {
                    status { isOk() }
                    content {
                        json("""
                            {
                              "_embedded" : {
                                "items" : [ ]
                              },
                              "_links" : {
                                "self" : {
                                  "href" : "https://example.com/items/search/fragment"
                                }
                              }
                            }
                            """.trimIndent())
                    }
                }
    }

}
