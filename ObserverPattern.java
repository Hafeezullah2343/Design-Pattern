package DesignPattern;

import java.util.ArrayList;
import java.util.List;

interface Observer{
    void update(String message);
}

class User implements Observer{
    String name;
    User(String name){
        this.name = name;
    }
    @Override
    public void update(String message) {
        System.out.println(name + " received: " + message);
    }
}

class Subject{
    private List<Observer> observers = new ArrayList<Observer>();
    public void subscribe(Observer observer){
        observers.add(observer);
    }
    public void unSubscribe(Observer observer){
        observers.remove(observer);
    }
    public void notifyObservers(String message){
        for(Observer observer : observers){
            observer.update(message);
        }
    }
}

class YoutubeChannel extends Subject{

    public void uploadVideo(String title){
        System.out.println("You uploaded video: " + title);
        notifyObservers(title);
    }
}


public class ObserverPattern {

    public static void main(String[] args) {

        YoutubeChannel youtubeChannel = new YoutubeChannel();
        Observer user1 = new User("Ali");
        Observer user2 = new User("Umar");

        youtubeChannel.subscribe(user1);
        youtubeChannel.subscribe(user2);

        youtubeChannel.unSubscribe(user1);
        youtubeChannel.uploadVideo("Java");
    }
}
