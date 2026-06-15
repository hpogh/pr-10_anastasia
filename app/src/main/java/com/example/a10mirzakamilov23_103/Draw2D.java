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

public class Draw2D extends View {

    private final Paint mPaint = new Paint();
    private final Rect mRect = new Rect();
    private final Bitmap mBitmap;

    public Draw2D(Context context) {
        super(context);

        Resources res = getResources();
        mBitmap = BitmapFactory.decodeResource(res, R.drawable.cat_bottom);
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);

        int width = canvas.getWidth();
        int height = canvas.getHeight();

        // Заливка холста белым цветом
        mPaint.setStyle(Paint.Style.FILL);
        mPaint.setColor(Color.WHITE);
        canvas.drawPaint(mPaint);

        // Солнце
        mPaint.setAntiAlias(true);
        mPaint.setColor(Color.YELLOW);
        canvas.drawCircle(width - 100, 100, 50, mPaint);

        // Лужайка
        mPaint.setColor(Color.GREEN);
        canvas.drawRect(0, height - 30, width, height, mPaint);

        // Текст
        mPaint.setColor(Color.BLUE);
        mPaint.setTextSize(64);
        canvas.drawText("Лужайка только для котов", 30, height - 32, mPaint);

        // Текст под углом
        int x = width - 350;
        int y = 250;
        mPaint.setColor(Color.GRAY);
        mPaint.setTextSize(42);
        String str2rotate = "Лучик солнца!";

        canvas.save();
        // Создаём ограничивающий прямоугольник для наклонного текста
        // поворачиваем холст по центру текста
        canvas.rotate(-45, x + mRect.exactCenterX(), y + mRect.exactCenterY());

        // Рисуем текст
        mPaint.setStyle(Paint.Style.FILL);
        canvas.drawText(str2rotate, x, y, mPaint);

        // восстанавливаем холст
        canvas.restore();

        // Кот в правом нижнем углу
        canvas.drawBitmap(mBitmap, width - mBitmap.getWidth() - 30, height - mBitmap.getHeight() - 100, mPaint);
    }
}
