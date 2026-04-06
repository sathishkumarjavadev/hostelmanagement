package com.sathish.hostel;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.sathish.hostel.entity.Room;
import com.sathish.hostel.repository.RoomRepository;

@SpringBootApplication
public class HostelApplication {

    public static void main(String[] args) {
        SpringApplication.run(HostelApplication.class, args);
    }

   @Bean
CommandLineRunner run(RoomRepository repo) {
    return args -> {

        if (repo.count() == 0) {

            char room = 'A';

            for (int i = 0; i < 10; i++) {

                for (int j = 1; j <= 4; j++) {

                    Room r = new Room();
                    r.setRoomNumber(room + "" + j); // A1, A2...
                    r.setStatus("Available");

                    repo.save(r);
                }

                room++;
            }

            System.out.println("Beds A1–J4 inserted successfully 🚀");
        }
    };
}
}