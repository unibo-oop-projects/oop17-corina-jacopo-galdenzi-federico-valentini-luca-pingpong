package src.controller;
public interface ThreadManagement {
    /**
     * the execution of the thread is resumed.
     */
    void resumeThread();
    /**
     * the execution of the thread is paused.
     */
    void pauseThread();
    /**
     * the execution of the thread is stopped.
     */
    void stopThread();
}
