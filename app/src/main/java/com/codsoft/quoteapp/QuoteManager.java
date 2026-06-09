package com.codsoft.quoteapp;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class QuoteManager {
    
    private final List<Quote> allQuotes;

    public QuoteManager() {
        allQuotes = new ArrayList<>();
        allQuotes.add(new Quote(-1, "The only way to do great work is to love what you do.", "Steve Jobs", "", false));
        allQuotes.add(new Quote(-1, "Life is what happens when you're busy making other plans.", "John Lennon", "", false));
        allQuotes.add(new Quote(-1, "The purpose of our lives is to be happy.", "Dalai Lama", "", false));
        allQuotes.add(new Quote(-1, "Get busy living or get busy dying.", "Stephen King", "", false));
        allQuotes.add(new Quote(-1, "You only live once, but if you do it right, once is enough.", "Mae West", "", false));
        allQuotes.add(new Quote(-1, "Many of life's failures are people who did not realize how close they were to success when they gave up.", "Thomas A. Edison", "", false));
        allQuotes.add(new Quote(-1, "If you want to live a happy life, tie it to a goal, not to people or things.", "Albert Einstein", "", false));
        allQuotes.add(new Quote(-1, "Never let the fear of striking out keep you from playing the game.", "Babe Ruth", "", false));
        allQuotes.add(new Quote(-1, "Money and success don’t change people; they merely amplify what is already there.", "Will Smith", "", false));
        allQuotes.add(new Quote(-1, "Your time is limited, so don’t waste it living someone else’s life.", "Steve Jobs", "", false));
        allQuotes.add(new Quote(-1, "Not how long, but how well you have lived is the main thing.", "Seneca", "", false));
        allQuotes.add(new Quote(-1, "If life were predictable it would cease to be life, and be without flavor.", "Eleanor Roosevelt", "", false));
        allQuotes.add(new Quote(-1, "The whole secret of a successful life is to find out what is one’s destiny to do, and then do it.", "Henry Ford", "", false));
        allQuotes.add(new Quote(-1, "In order to write about life first you must live it.", "Ernest Hemingway", "", false));
        allQuotes.add(new Quote(-1, "The big lesson in life, baby, is never be scared of anyone or anything.", "Frank Sinatra", "", false));
        allQuotes.add(new Quote(-1, "Sing like no one’s listening, love like you’ve never been hurt, dance like nobody’s watching, and live like it’s heaven on earth.", "Unknown", "", false));
        allQuotes.add(new Quote(-1, "Curiosity about life in all of its aspects, I think, is still the secret of great creative people.", "Leo Burnett", "", false));
        allQuotes.add(new Quote(-1, "Life is not a problem to be solved, but a reality to be experienced.", "Soren Kierkegaard", "", false));
        allQuotes.add(new Quote(-1, "The unexamined life is not worth living.", "Socrates", "", false));
        allQuotes.add(new Quote(-1, "Turn your wounds into wisdom.", "Oprah Winfrey", "", false));
        allQuotes.add(new Quote(-1, "The way I see it, if you want the rainbow, you gotta put up with the rain.", "Dolly Parton", "", false));
        allQuotes.add(new Quote(-1, "Do all the good you can, for all the people you can, in all the ways you can, as long as you can.", "Hillary Clinton", "", false));
        allQuotes.add(new Quote(-1, "Don’t settle for what life gives you; make life better and build something.", "Ashton Kutcher", "", false));
        allQuotes.add(new Quote(-1, "Everybody wants to be famous, but nobody wants to do the work.", "Kevin Hart", "", false));
        allQuotes.add(new Quote(-1, "When we do the best we can, we never know what miracle is wrought in our life or the life of another.", "Helen Keller", "", false));
        allQuotes.add(new Quote(-1, "Everything negative – pressure, challenges – is all an opportunity for me to rise.", "Kobe Bryant", "", false));
        allQuotes.add(new Quote(-1, "I like criticism. It makes you strong.", "LeBron James", "", false));
        allQuotes.add(new Quote(-1, "You never really learn much from hearing yourself speak.", "George Clooney", "", false));
        allQuotes.add(new Quote(-1, "Life imposes things on you that you can’t control, but you still have the choice of how you’re going to live through this.", "Celine Dion", "", false));
        allQuotes.add(new Quote(-1, "Life is never easy. There is work to be done and obligations to be met.", "John F. Kennedy", "", false));
        allQuotes.add(new Quote(-1, "Live for each second without hesitation.", "Elton John", "", false));
    }

    public Quote getRandomQuote() {
        String dateString = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        int index = new java.util.Random().nextInt(allQuotes.size());
        Quote selected = new Quote(
            allQuotes.get(index).getId(),
            allQuotes.get(index).getText(),
            allQuotes.get(index).getAuthor(),
            dateString,
            allQuotes.get(index).isFavorite()
        );
        return selected;
    }
}
