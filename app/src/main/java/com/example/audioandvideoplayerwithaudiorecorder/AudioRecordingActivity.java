package com.example.audioandvideoplayerwithaudiorecorder;

import android.Manifest;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AudioRecordingActivity extends AppCompatActivity {


    Button playRecording,stopRecording;

    MediaRecorder mediaRecorder;
    MediaPlayer mediaPlayer;

    String filePath;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_audio_recording);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        playRecording = findViewById(R.id.playRecording);
        stopRecording = findViewById(R.id.stopRecording);

        Button playAudio = findViewById(R.id.playAudio);

        filePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) +"/myrecording.3gp";
        playAudio.setOnClickListener(v -> playRecordingFile());

        playRecording.setOnClickListener(v->{
            if(checkPermission()){
                playRecording();
            }else{
                requestPermissions();
            }
        });

        stopRecording.setOnClickListener(v->{
            stopRecording();
        });

    }
    void playRecordingFile() {
        try {
            mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(filePath);
            mediaPlayer.prepare();
            mediaPlayer.start();

            Toast.makeText(this, "Playing recording", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    void playRecording(){
        try {
            mediaRecorder = new MediaRecorder();
            mediaRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
            mediaRecorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
            mediaRecorder.setOutputFile(filePath);
            mediaRecorder.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);

            mediaRecorder.prepare();
            mediaRecorder.start();

            playRecording.setEnabled(false);
            stopRecording.setEnabled(true);
            Toast.makeText(this,"Recording started",Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }

    void stopRecording(){
        try {
            mediaRecorder.stop();
            mediaRecorder.release();
            mediaRecorder = null;

            playRecording.setEnabled(true);
            stopRecording.setEnabled(false);
            Toast.makeText(this,"Recording stopped",Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    boolean checkPermission(){
        return ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED;
    }
    void requestPermissions(){
       ActivityCompat.requestPermissions(this,new String[]{Manifest.permission.RECORD_AUDIO},101);

    }
}