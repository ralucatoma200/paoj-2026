package com.pao.laboratory09.exercise2;

import com.pao.laboratory09.exercise1.TipTranzactie;

import java.io.*;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Scanner;

public class Main {

    private static final String OUTPUT_FILE = "output/lab09_ex2.bin";
    private static final int RECORD_SIZE = 32;

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine().trim());

        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(OUTPUT_FILE))) {

            for (int i = 0; i < n; i++) {
                String[] p = sc.nextLine().split("\\s+");

                int id = Integer.parseInt(p[0]);
                double suma = Double.parseDouble(p[1]);
                String data = p[2];
                TipTranzactie tip = TipTranzactie.valueOf(p[3]);

                dos.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(id).array());
                dos.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(suma).array());

                byte[] d = new byte[10];
                byte[] r = data.getBytes();

                for (int j = 0; j < 10; j++) {
                    d[j] = (byte) ((j < r.length) ? r[j] : ' ');
                }

                dos.write(d);
                dos.writeByte(tip == TipTranzactie.CREDIT ? 0 : 1);
                dos.writeByte(0);
                dos.write(new byte[8]);
            }
        }

        RandomAccessFile raf = new RandomAccessFile(OUTPUT_FILE, "rw");

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] c = line.split("\\s+");

            switch (c[0]) {

                case "READ": {
                    int idx = Integer.parseInt(c[1]);
                    System.out.println(read(raf, idx));
                    break;
                }

                case "UPDATE": {
                    int idx = Integer.parseInt(c[1]);
                    byte status = encode(c[2]);

                    raf.seek((long) idx * RECORD_SIZE + 23);
                    raf.writeByte(status);

                    System.out.println("Updated [" + idx + "]: " + c[2]);
                    break;
                }

                case "PRINT_ALL": {
                    int total = (int) (raf.length() / RECORD_SIZE);
                    for (int i = 0; i < total; i++) {
                        System.out.println(read(raf, i));
                    }
                    break;
                }
            }
        }

        raf.close();
    }

    private static String read(RandomAccessFile raf, int idx) throws IOException {

        raf.seek((long) idx * RECORD_SIZE);

        byte[] b = new byte[RECORD_SIZE];
        raf.readFully(b);

        ByteBuffer bb = ByteBuffer.wrap(b).order(ByteOrder.LITTLE_ENDIAN);

        int id = bb.getInt();
        double suma = bb.getDouble();

        byte[] d = new byte[10];
        bb.get(d);
        String data = new String(d).trim();

        byte tip = bb.get();
        byte status = bb.get();

        String tipStr = (tip == 0) ? "CREDIT" : "DEBIT";

        String statusStr = switch (status) {
            case 0 -> "PENDING";
            case 1 -> "PROCESSED";
            case 2 -> "REJECTED";
            default -> "UNKNOWN";
        };

        String sumaStr = String.format(java.util.Locale.US, "%.2f", suma);

        return "[" + idx + "] id=" + id +
                " data=" + data +
                " tip=" + tipStr +
                " suma=" + sumaStr +
                " RON status=" + statusStr;
    }

    private static byte encode(String s) {
        return switch (s) {
            case "PENDING" -> 0;
            case "PROCESSED" -> 1;
            case "REJECTED" -> 2;
            default -> 0;
        };
    }
}