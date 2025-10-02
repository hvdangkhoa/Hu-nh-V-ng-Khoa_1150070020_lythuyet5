package com.example.lythuyet5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnFadeInXml, btnFadeInCode, btnFadeOutXml, btnFadeOutCode,
            btnBlinkXml, btnBlinkCode, btnZoomInXml, btnZoomInCode,
            btnZoomOutXml, btnZoomOutCode, btnRotateXml, btnRotateCode,
            btnMoveXml, btnMoveCode, btnSlideUpXml, btnSlideUpCode,
            btnBounceXml, btnBounceCode, btnCombineXml, btnCombineCode;

    private ImageView ivUitLogo;
    private Animation.AnimationListener animationListener;
    // ====================== Các hàm khởi tạo Animation bằng code ======================

    private Animation initFadeInAnimation() {
        Animation animation = new android.view.animation.AlphaAnimation(0f, 1f);
        animation.setDuration(2000);
        animation.setFillAfter(true);
        animation.setAnimationListener(animationListener);
        return animation;
    }

    private Animation initFadeOutAnimation() {
        Animation animation = new android.view.animation.AlphaAnimation(1f, 0f);
        animation.setDuration(2000);
        animation.setFillAfter(true);
        animation.setAnimationListener(animationListener);
        return animation;
    }

    private Animation initZoomInAnimation() {
        Animation animation = new android.view.animation.ScaleAnimation(
                0.1f, 1.0f, 0.1f, 1.0f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        animation.setDuration(2000);
        animation.setFillAfter(true);
        animation.setAnimationListener(animationListener);
        return animation;
    }

    private Animation initZoomOutAnimation() {
        Animation animation = new android.view.animation.ScaleAnimation(
                1.0f, 0.1f, 1.0f, 0.1f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        animation.setDuration(2000);
        animation.setFillAfter(true);
        animation.setAnimationListener(animationListener);
        return animation;
    }

    private Animation initRotateAnimation() {
        Animation animation = new android.view.animation.RotateAnimation(
                0, 360,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        animation.setDuration(2000);
        animation.setFillAfter(true);
        animation.setAnimationListener(animationListener);
        return animation;
    }

    private Animation initMoveAnimation() {
        Animation animation = new android.view.animation.TranslateAnimation(
                0, 200, 0, 200);
        animation.setDuration(2000);
        animation.setFillAfter(true);
        animation.setAnimationListener(animationListener);
        return animation;
    }

    private Animation initSlideUpAnimation() {
        Animation animation = new android.view.animation.TranslateAnimation(
                0, 0, 200, 0);
        animation.setDuration(2000);
        animation.setFillAfter(true);
        animation.setAnimationListener(animationListener);
        return animation;
    }

    private Animation initBounceAnimation() {
        android.view.animation.ScaleAnimation animation = new android.view.animation.ScaleAnimation(
                0.7f, 1f, 0.7f, 1f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        animation.setDuration(500);
        animation.setRepeatCount(5);
        animation.setRepeatMode(Animation.REVERSE);
        animation.setAnimationListener(animationListener);
        return animation;
    }

    private Animation initCombineAnimation() {
        android.view.animation.AnimationSet set = new android.view.animation.AnimationSet(true);

        Animation fade = new android.view.animation.AlphaAnimation(0f, 1f);
        fade.setDuration(2000);

        Animation rotate = new android.view.animation.RotateAnimation(
                0, 360,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f);
        rotate.setDuration(2000);

        set.addAnimation(fade);
        set.addAnimation(rotate);

        set.setAnimationListener(animationListener);
        return set;
    }


    // Ánh xạ view từ layout
    private void findViewsByIds() {
        ivUitLogo = (ImageView) findViewById(R.id.iv_uit_logo);

        btnFadeInXml = (Button) findViewById(R.id.btn_fade_in_xml);
        btnFadeInCode = (Button) findViewById(R.id.btn_fade_in_code);
        btnFadeOutXml = (Button) findViewById(R.id.btn_fade_out_xml);
        btnFadeOutCode = (Button) findViewById(R.id.btn_fade_out_code);

        btnBlinkXml = (Button) findViewById(R.id.btn_blink_xml);
        btnBlinkCode = (Button) findViewById(R.id.btn_blink_code);
        btnZoomInXml = (Button) findViewById(R.id.btn_zoom_in_xml);
        btnZoomInCode = (Button) findViewById(R.id.btn_zoom_in_code);

        btnZoomOutXml = (Button) findViewById(R.id.btn_zoom_out_xml);
        btnZoomOutCode = (Button) findViewById(R.id.btn_zoom_out_code);
        btnRotateXml = (Button) findViewById(R.id.btn_rotate_xml);
        btnRotateCode = (Button) findViewById(R.id.btn_rotate_code);

        btnMoveXml = (Button) findViewById(R.id.btn_move_xml);
        btnMoveCode = (Button) findViewById(R.id.btn_move_code);
        btnSlideUpXml = (Button) findViewById(R.id.btn_slide_up_xml);
        btnSlideUpCode = (Button) findViewById(R.id.btn_slide_up_code);

        btnBounceXml = (Button) findViewById(R.id.btn_bounce_xml);
        btnBounceCode = (Button) findViewById(R.id.btn_bounce_code);
        btnCombineXml = (Button) findViewById(R.id.btn_combine_xml);
        btnCombineCode = (Button) findViewById(R.id.btn_combine_code);
    }

    // Khởi tạo listener cho animation
    private void initVariables() {
        animationListener = new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                Toast.makeText(getApplicationContext(),
                        "Animation Stopped",
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        };
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ view
        findViewsByIds();
        initVariables();

        // ================== Gắn animation từ XML ==================
        handleClickAnimationCode(btnFadeInXml,
                AnimationUtils.loadAnimation(this, R.anim.anim_fade_in));
        handleClickAnimationCode(btnFadeOutXml,
                AnimationUtils.loadAnimation(this, R.anim.anim_fade_out));
        handleClickAnimationCode(btnBlinkXml,
                AnimationUtils.loadAnimation(this, R.anim.anim_blink));
        handleClickAnimationCode(btnZoomInXml,
                AnimationUtils.loadAnimation(this, R.anim.anim_zoom_in));
        handleClickAnimationCode(btnZoomOutXml,
                AnimationUtils.loadAnimation(this, R.anim.anim_zoom_out));
        handleClickAnimationCode(btnRotateXml,
                AnimationUtils.loadAnimation(this, R.anim.anim_rotate));
        handleClickAnimationCode(btnMoveXml,
                AnimationUtils.loadAnimation(this, R.anim.anim_move));
        handleClickAnimationCode(btnSlideUpXml,
                AnimationUtils.loadAnimation(this, R.anim.anim_slide_up));
        handleClickAnimationCode(btnBounceXml,
                AnimationUtils.loadAnimation(this, R.anim.anim_bounce));
        handleClickAnimationCode(btnCombineXml,
                AnimationUtils.loadAnimation(this, R.anim.anim_combine));

        // ================== Gắn animation bằng CODE ==================
        handleClickAnimationCode(btnFadeInCode, initFadeInAnimation());
        handleClickAnimationCode(btnFadeOutCode, initFadeOutAnimation());
        handleClickAnimationCode(btnZoomInCode, initZoomInAnimation());
        handleClickAnimationCode(btnZoomOutCode, initZoomOutAnimation());
        handleClickAnimationCode(btnRotateCode, initRotateAnimation());
        handleClickAnimationCode(btnMoveCode, initMoveAnimation());
        handleClickAnimationCode(btnSlideUpCode, initSlideUpAnimation());
        handleClickAnimationCode(btnBounceCode, initBounceAnimation());
        handleClickAnimationCode(btnCombineCode, initCombineAnimation());
        ivUitLogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, lab5.class);
                startActivity(intent);
                // Gọi animation fade khi chuyển Activity
                overridePendingTransition(R.anim.anim_move, R.anim.anim_move);
            }
        });
    }

    // Hàm xử lý Animation bằng Code
    private void handleClickAnimationCode(Button btn, final Animation animation) {
        // Handle onClickListener để start animation
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivUitLogo.startAnimation(animation);
            }
        });
    }



}
