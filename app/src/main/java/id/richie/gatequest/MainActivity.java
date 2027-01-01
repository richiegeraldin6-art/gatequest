package id.richie.gatequest;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;
import java.util.*;

public class MainActivity extends Activity {
    LinearLayout root;
    TextView prompt, status;
    EditText answer;
    Button submit, next;
    boolean unlocked = false;
    int current = 0;
    final String[][] qs = {
        {"MATH • EASY", "18 × 4 = ?", "72"},
        {"ENGLISH • BASIC", "Apa arti kata “reliable”?", "dapat diandalkan"},
        {"CODING • BASIC", "HTML dipakai untuk membuat struktur halaman web. (ya/tidak)", "ya"},
        {"RECALL • PROJECT", "Apa nama bisnis thrift yang sedang kamu rencanakan?", "nano thrift"},
        {"CODING • BASIC", "CSS digunakan untuk mengatur tampilan halaman web. (ya/tidak)", "ya"},
        {"ENGLISH • BASIC", "Lengkapi: I ___ learning full-stack development.", "am"}
    };

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(12,15,22));
        getWindow().setNavigationBarColor(Color.rgb(12,15,22));
        showChallenge();
    }
    GradientDrawable bg(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d;
    }
    TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    void base(String eyebrow, String heading, String sub) {
        root = new LinearLayout(this); root.setOrientation(1); root.setPadding(26,42,26,24);
        root.setBackgroundColor(Color.rgb(12,15,22)); root.setGravity(Gravity.CENTER_VERTICAL);
        setContentView(root);
        TextView e=text(eyebrow,12,Color.rgb(111,168,255),true); root.addView(e);
        TextView h=text(heading,30,Color.WHITE,true); LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2); hp.topMargin=14; root.addView(h,hp);
        TextView s=text(sub,15,Color.rgb(164,174,190),false); LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,-2); sp.topMargin=10; root.addView(s,sp);
    }
    void showChallenge() {
        unlocked=false;
        current = new Random().nextInt(qs.length);
        base("GATEQUEST  /  MENTAL WARM-UP", "Selesaikan dulu.", "Jawab satu tantangan untuk membuka Home.");
        LinearLayout card=new LinearLayout(this); card.setOrientation(1); card.setPadding(20,22,20,20); card.setBackground(bg(Color.rgb(25,31,43),22));
        LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2); cp.topMargin=30; root.addView(card,cp);
        card.addView(text(qs[current][0],11,Color.rgb(111,168,255),true));
        prompt=text(qs[current][1],22,Color.WHITE,true); LinearLayout.LayoutParams pp=new LinearLayout.LayoutParams(-1,-2); pp.topMargin=18; card.addView(prompt,pp);
        answer=new EditText(this); answer.setSingleLine(true); answer.setTextColor(Color.WHITE); answer.setHintTextColor(Color.rgb(130,140,155));
        answer.setHint("Tulis jawaban"); answer.setPadding(16,12,16,12); answer.setBackground(bg(Color.rgb(38,46,61),14));
        LinearLayout.LayoutParams ap=new LinearLayout.LayoutParams(-1,-2); ap.topMargin=22; card.addView(answer,ap);
        submit=new Button(this); submit.setText("Periksa jawaban"); submit.setTextColor(Color.WHITE); submit.setAllCaps(false); submit.setBackground(bg(Color.rgb(52,112,220),14));
        LinearLayout.LayoutParams bp=new LinearLayout.LayoutParams(-1,54); bp.topMargin=18; card.addView(submit,bp);
        status=text("",14,Color.rgb(255,174,116),false); LinearLayout.LayoutParams st=new LinearLayout.LayoutParams(-1,-2); st.topMargin=14; card.addView(status,st);
        submit.setOnClickListener(v -> check());
        TextView foot=text("Offline • Tidak ada akun • Tidak mengirim data",12,Color.rgb(110,121,139),false);
        LinearLayout.LayoutParams fp=new LinearLayout.LayoutParams(-1,-2); fp.topMargin=26; root.addView(foot,fp);
    }
    void check() {
        String a=answer.getText().toString().trim().toLowerCase(Locale.ROOT);
        String expected=qs[current][2].toLowerCase(Locale.ROOT);
        if (a.equals(expected)) showHome();
        else status.setText("Belum tepat. Coba lagi.");
    }
    void showHome() {
        unlocked=true;
        base("GATEQUEST  /  UNLOCKED", "Home.", "Challenge selesai. Sekarang kamu bisa lanjut.");
        LinearLayout card=new LinearLayout(this); card.setOrientation(1); card.setPadding(20,22,20,20); card.setBackground(bg(Color.rgb(25,31,43),22));
        LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2); cp.topMargin=30; root.addView(card,cp);
        card.addView(text("GOOD WORK",12,Color.rgb(111,168,255),true));
        TextView msg=text("Satu langkah kecil sudah beres.",20,Color.WHITE,true); LinearLayout.LayoutParams mp=new LinearLayout.LayoutParams(-1,-2); mp.topMargin=14; card.addView(msg,mp);
        Button again=new Button(this); again.setText("Tantangan berikutnya"); again.setAllCaps(false); again.setTextColor(Color.WHITE); again.setBackground(bg(Color.rgb(52,112,220),14));
        LinearLayout.LayoutParams ap=new LinearLayout.LayoutParams(-1,54); ap.topMargin=24; card.addView(again,ap);
        again.setOnClickListener(v -> showChallenge());
    }
    @Override public void onBackPressed() {
        if (unlocked) showChallenge(); else super.onBackPressed();
    }
}
