package com.example.audioandvideoplayerwithaudiorecorder;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button playSong = findViewById(R.id.button);
        Button stopSong = findViewById(R.id.button2);
        playSong.setOnClickListener(v->{
            mediaPlayer = MediaPlayer.create(this,R.raw.groovy);
           mediaPlayer.start();
        });
        stopSong.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
                mediaPlayer.reset();   // important if you want to play again
            }
        });

        Button videoPlayback = findViewById(R.id.button3);

        videoPlayback.setOnClickListener(v->{
            startActivity(new Intent(MainActivity.this,VideoPlayAcitivity.class));
        });

        Button audioRecorder = findViewById(R.id.button4);
        audioRecorder.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this,AudioRecordingActivity.class);
            startActivity(intent);

        });

        Button videoRecording = findViewById(R.id.button5);
        videoRecording.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this, VideoRecordingAcitivity.class);
            startActivity(intent);
        });





    }
}