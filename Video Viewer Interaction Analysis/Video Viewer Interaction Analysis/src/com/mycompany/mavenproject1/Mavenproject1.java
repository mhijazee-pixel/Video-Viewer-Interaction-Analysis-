package com.mycompany.mavenproject1;

import model.*;

public class Mavenproject1 {

    public static void main(String[] args) {

        User user = new User(1,"Ahmad","ahmad@email.com");
        Video video = new Video(101,"Java Tutorial",120.5);
        InteractionEvent event = new InteractionEvent(1,"Play",10.2);
        AnalyticsReport report = new AnalyticsReport(1,80.5,75.0);

        System.out.println(user.getName());
        System.out.println(video.getTitle());
        System.out.println(event.getEventType());
        System.out.println(report.getCompletionRate());
    }
}