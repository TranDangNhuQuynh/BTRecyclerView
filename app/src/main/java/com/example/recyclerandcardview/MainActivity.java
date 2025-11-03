package com.example.recyclerandcardview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements androidVersionAdapter.ItemClicked {

    private RecyclerView recyclerView;
    private androidVersionAdapter myAdapter;
    private ArrayList<androidVersion> androidList;
    private Button btAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ view
        recyclerView = findViewById(R.id.ListR);
        btAdd = findViewById(R.id.btadd);

        // Tạo danh sách dữ liệu ban đầu
        androidList = new ArrayList<>();
        androidList.add(new androidVersion("Phấn phủ Zeesea", "120k", "Phấn phủ Zeesea"));
        androidList.add(new androidVersion("Kem lót", "180k", "Kem lót"));
        androidList.add(new androidVersion("Son môi bánh kem", "150k", "Son môi bánh kem"));
        androidList.add(new androidVersion("Son môi", "200k", "Son môi"));
        androidList.add(new androidVersion("Khóa nền", "220k", "Khóa nền"));
        androidList.add(new androidVersion("Son Zeesea", "230k", "Son Zeesae"));
        androidList.add(new androidVersion("Kem má hồng", "190k", "Kem má hồng"));
        androidList.add(new androidVersion("Kẻ mắt Zeesea", "170k", "Kẻ mắt zeesea"));
        androidList.add(new androidVersion("Lollipop", "5.0–5.1.1", "lollipop"));
        androidList.add(new androidVersion("Marshmallow", "6.0–6.0.1", "marshmallow"));

        // Thiết lập RecyclerView
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Khởi tạo adapter
        myAdapter = new androidVersionAdapter(this, androidList);
        recyclerView.setAdapter(myAdapter);

        // Nút thêm sản phẩm
        btAdd.setOnClickListener(v -> {
            androidList.add(new androidVersion("Android Q", "10.0", "Android Q"));
            myAdapter.notifyDataSetChanged();
        });
    }

    // Khi click vào 1 item trong RecyclerView
    @Override
    public void onItemClicked(int index) {
        androidVersion item = androidList.get(index);
        Toast.makeText(this,
                "Tên: " + item.getName() + "\nGiá: " + item.getVersion(),
                Toast.LENGTH_SHORT).show();
    }
}
