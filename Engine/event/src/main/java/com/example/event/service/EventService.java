package com.example.event.service;

import com.example.event.Enums.EventIntent;
import com.example.event.model.event;
import com.example.event.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public String processEvent(event eventModel){

        // Save the event to the database
        event savedEvent = eventRepository.save(eventModel);
        // Process the event based on its intent
        if (savedEvent.getIntent() == EventIntent.ACQUIRER) {
            // Handle acquirer logic
            return "Processed ACQUIRER event with ID: " + savedEvent.getEventId();
        } else if (savedEvent.getIntent() == EventIntent.REFUND) {
            // Handle refund logic
            return "Processed REFUND event with ID: " + savedEvent.getEventId();
        } else if (savedEvent.getIntent() == EventIntent.CALCULATE) {
            // Handle calculate logic
            return "Processed CALCULATE event with ID: " + savedEvent.getEventId();
        }


        return null;
    }
}
