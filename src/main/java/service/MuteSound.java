package service;
@lombok.ToString

public class MuteSound implements SoundBehavior {
    public MuteSound() {
    }

    @Override
    public void MakeSound(){
        System.out.println("...");
    }
}
