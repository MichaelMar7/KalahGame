package org.kalahgame;

public class GameThread implements Runnable {

    private final Kalah kalah;
    private boolean running = false;
    private int frames, ticks;

    public static final int FPS = 60;

    public GameThread(Kalah kalah) {
        this.kalah = kalah;
    }

    @Override
    public void run() {
        long lastTime = System.nanoTime();
        double nsPerTick = 1000000000.0 / FPS;

        int frames = 0;
        int ticks = 0;

        long lastTimer = System.currentTimeMillis();
        double delta = 0;

        while (running) {
            long now = System.nanoTime();
            delta += (now - lastTime) / nsPerTick;
            lastTime = now;

            while (delta >= 1) {
                tick();
                ticks++;
                delta--;
            }

            frames++;
//            game.repaint();

            if (System.currentTimeMillis() - lastTimer >= 1000) {
                lastTimer += 1000;

                this.frames = frames;
                this.ticks = ticks;

                frames = 0;
                ticks = 0;

                printStats();
            }
        }

    }

    public void tick() {

    }

    public boolean isRunning() {
        return running;
    }

    public void start() {
        new Thread(this).start();
        running = true;
    }

    public void stop() {
        running = false;
    }

    private void printStats() {
        System.out.println("FPS: " + frames + " | Ticks: " + ticks);
    }
}
