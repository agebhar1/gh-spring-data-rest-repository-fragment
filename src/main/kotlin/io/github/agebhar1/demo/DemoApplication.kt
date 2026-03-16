package io.github.agebhar1.demo

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.repository.Repository
import org.springframework.data.rest.core.annotation.RepositoryRestResource
import java.util.UUID

@Entity
class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    var id: UUID? = null

    lateinit var value: String

}

interface SearchRepository {
    fun fragment(): Iterable<Item>
}

class SearchRepositoryImpl : SearchRepository {
    override fun fragment(): Iterable<Item> {
        return emptyList()
    }
}

@RepositoryRestResource
interface EntityRepository : Repository<Item, UUID>, SearchRepository {
    fun findAll(): Iterable<Item>
}

@SpringBootApplication
class DemoApplication

fun main(args: Array<String>) {
    runApplication<DemoApplication>(*args)
}
