package org.example.eventsystemvalidation.Controller;
import jakarta.validation.Valid;
import org.example.eventsystemvalidation.Api.ApiResponse;
import org.example.eventsystemvalidation.Model.EventModel;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<EventModel> eventsArray = new ArrayList<>();

    @PostMapping("/create")
    public ResponseEntity createEvent(@RequestBody @Valid EventModel eventModel, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        eventsArray.add(eventModel);
        return ResponseEntity.status(201).body(new ApiResponse("Event created successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity getEvents() {
        return ResponseEntity.status(200).body(eventsArray);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity updateEvent(@PathVariable int id, @RequestBody @Valid EventModel eventModel, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        for (int i = 0; i < eventsArray.size(); i++) {
            if (eventsArray.get(i).getId() == id) {
                eventsArray.set(i, eventModel);
                return ResponseEntity.status(200).body(new ApiResponse("Event updated"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteEvent(@PathVariable int id) {
        for (int i = 0; i < eventsArray.size(); i++) {
            if (eventsArray.get(i).getId() == id) {
                eventsArray.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("Event deleted"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event not found"));
    }

    @PutMapping("/change-capacity/{id}/{capacity}")
    public ResponseEntity changeCapacity(@PathVariable int id, @PathVariable int capacity) {
        if (capacity <= 25) {
            return ResponseEntity.status(400).body(new ApiResponse("Capacity must be more than 25"));
        }
        for (EventModel event : eventsArray) {
            if (event.getId() == id) {
                event.setCapacity(capacity);
                return ResponseEntity.status(200).body(new ApiResponse("Capacity updated"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event not found"));
    }

    @GetMapping("/search/{id}")
    public ResponseEntity getEventByTitle(@PathVariable @Valid int id) {
        for (EventModel event : eventsArray) {
            if (event.getId() == id) {
                return ResponseEntity.status(200).body(event);
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Event not found"));
    }
}