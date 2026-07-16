package com.example.final1;

import android.app.Activity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import java.util.Random;

public class MainActivity extends Activity {

    private ImageView ivMain;
    private Animation scaleAnim, rotateAnim;
    private Random random;
    private int currentImgIndex; // 当前显示的图片编号 1-7

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ivMain = (ImageView) findViewById(R.id.iv_main);
        random = new Random();

        // 加载两种动画
        scaleAnim = AnimationUtils.loadAnimation(this, R.anim.scale_click);
        rotateAnim = AnimationUtils.loadAnimation(this, R.anim.rotate_click);

        // 进入页面随机显示一张图片
        randomImage();

        // 图片点击事件
        ivMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 随机选择动画：0=缩放，1=旋转
                int animType = random.nextInt(2);
                if (animType == 0) {
                    v.startAnimation(scaleAnim);
                } else {
                    v.startAnimation(rotateAnim);
                }
                // 播放当前图片对应的音效
                playAudio(currentImgIndex);
            }
        });
    }

    /**
     * 随机切换1-7号图片
     */
    private void randomImage() {
        currentImgIndex = random.nextInt(7) + 1;
        int drawableResId = getResources().getIdentifier("p" + currentImgIndex, "drawable", getPackageName());
        ivMain.setImageResource(drawableResId);
    }

    /**
     * 播放对应编号的音效
     */
    private void playAudio(int num) {
        int rawResId = getResources().getIdentifier("m" + num, "raw", getPackageName());
        MediaPlayer mp = MediaPlayer.create(this, rawResId);
        if (mp != null) {
            mp.start();
            mp.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override
                public void onCompletion(MediaPlayer mp) {
                    mp.release();
                }
            });
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}