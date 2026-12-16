package de.othr.vs.service;

import de.othr.vs.entity.Task;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
// Alle Methoden unter /tasks
@Path("tasks")
@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
@Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})


public class TaskService {

    private static final Map<Integer, Task> tasks = new ConcurrentHashMap<>();
    private static final AtomicInteger nextId = new AtomicInteger(1);
    private static final Object monitor = new Object();


    // POST /api/tasks
    @POST
    public Task create(Task neu) {
        Task task = new Task();
        task.setId(nextId.getAndIncrement());
        task.setDescription(neu.getDescription());
        task.setDone(false);
        tasks.put(task.getId(), task);
        return task;
    }


    // GET /api/tasks
    @GET
    public List<Task> readAll() {
        return new ArrayList<>(tasks.values());
    }


    // GET /api/tasks/{id}
    @GET
    @Path("{id}")
    public Task read(@PathParam("id") int id) {
        Task task = tasks.get(id);
        if (task == null) {
            throw new NotFoundException("Aufgabe " + id + " nicht gefunden");
        }
        return task;
    }


    // PUT /api/tasks/{id}
    @PUT
    @Path("{id}")
    public Task update(@PathParam("id") int id, Task neu) {
        synchronized (monitor) {
            Task task = tasks.get(id);
            if (task == null) {
                throw new NotFoundException("Aufgabe " + id + " nicht gefunden");
            }
            if (neu.getDescription() != null) {
                task.setDescription(neu.getDescription());
            }
            task.setDone(neu.isDone());
            return task;
        }
    }


    // DELETE /api/tasks/{id}
    @DELETE
    @Path("{id}")
    public Task delete(@PathParam("id") int id) {
        Task alt = tasks.remove(id);
        if (alt == null) {
            throw new NotFoundException("Aufgabe " + id + " nicht gefunden");
        }
        return alt;
    }
}
