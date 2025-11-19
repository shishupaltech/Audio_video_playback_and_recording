package com.example.audioandvideoplayerwithaudiorecorder;

import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class VideoPlayAcitivity extends AppCompatActivity {

    Button playVideo,pauseVideo,stopVideo;
    MediaController mediaController;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_video_play_acitivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        playVideo = findViewById(R.id.playvideo);
        pauseVideo = findViewById(R.id.pauseVideo);
        stopVideo = findViewById(R.id.stopvideo);
        VideoView videoView = findViewById(R.id.videoView);
        mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);
        String rawPath = "android.resource://"+getPackageName()+"/"+R.raw.shishupal;
        playVideo.setOnClickListener(v->{
            Uri uri = Uri.parse(rawPath);
            videoView.setVideoURI(uri);
            videoView.start();

        });
        pauseVideo.setOnClickListener(v -> {
            if (videoView.isPlaying()) {
                videoView.pause();
                pauseVideo.setText("Video Resume");
            }else{
                videoView.start();
                pauseVideo.setText("Video Pause");
            }
        });

        stopVideo.setOnClickListener(v -> {
            videoView.stopPlayback();
            videoView.resume();
        });

    }
}