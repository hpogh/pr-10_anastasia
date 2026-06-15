package com.example.a10mirzakamilov23_103;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;

public class Draw2DMy extends View {

    private final Paint mPaint = new Paint();
    private final Rect mRect = new Rect();
    private final Bitmap mBitmap;

    public Draw2DMy(Context context) {
        super(context);

        Resources res = getResources();
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.cat_bottom);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        int width = getWidth();
        int height = getHeight();

        // Ночное небо
        mPaint.setStyle(Paint.Style.FILL);
        mPaint.setColor(Color.parseColor("#000022"));
        canvas.drawPaint(mPaint);

        // Луна
        mPaint.setAntiAlias(true);
        mPaint.setColor(Color.LTGRAY);
        canvas.drawCircle(width - 100, 100, 50, mPaint);

        // Темная лужайка
        mPaint.setColor(Color.parseColor("#003300"));
        canvas.drawRect(0, height - 100, width, height, mPaint);

        // Текст
        mPaint.setColor(Color.WHITE);
        mPaint.setTextSize(64);
        canvas.drawText("Ночной патруль котов", 50, height - 120, mPaint);

        // Текст под углом
        int x = width - 350;
        int y = 250;
        mPaint.setColor(Color.parseColor("#AAAAAA"));
        mPaint.setTextSize(42);
        String str2rotate = "Лунный свет!";

        canvas.save();

        canvas.rotate(-45, x + mRect.exactCenterX(), y + mRect.exactCenterY());

        mPaint.setStyle(Paint.Style.FILL);
        canvas.drawText(str2rotate, x, y, mPaint);
        canvas.restore();

        // Кот
        canvas.drawBitmap(mBitmap, width - mBitmap.getWidth() - 30, height - mBitmap.getHeight() - 100, mPaint);
    }
}