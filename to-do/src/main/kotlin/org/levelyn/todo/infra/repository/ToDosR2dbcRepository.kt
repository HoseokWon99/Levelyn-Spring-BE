package org.levelyn.todo.infra.repository

import org.levelyn.todo.infra.entity.ToDoEntity
import org.springframework.data.repository.reactive.ReactiveCrudRepository

interface ToDosR2dbcRepository : ReactiveCrudRepository<ToDoEntity, Long>
