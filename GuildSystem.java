import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;

public class GuildSystem {

    public static void main(String[] args) {

        // =========================
        // 1. SET (Anti ID Dobel)
        // =========================
        HashSet<String> registeredID = new HashSet<>();

        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // duplikat, akan ditolak oleh Set

        // Output jumlah data unik
        System.out.println("Jumlah ID terdaftar: " + registeredID.size());


        // =========================
        // 2. LIST (History Login)
        // =========================
        ArrayList<String> loginHistory = new ArrayList<>();

        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // Looping isi login history
        System.out.println("\nLogin History:");
        for (String log : loginHistory) {
            System.out.println(log);
        }


        // =========================
        // 3. MAP (Database Job Class)
        // =========================
        HashMap<String, String> memberJob = new HashMap<>();

        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // Ambil data job berdasarkan ID
        // NOTE: ini bagian WAJIB dikomentari sesuai soal
        String jobA02 = memberJob.get("A02"); // mengambil job dari ID A02 secara langsung (cepat tanpa looping)
        System.out.println("\nJob A02: " + jobA02);
    }
}