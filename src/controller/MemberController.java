package controller;

import dao.MemberDAO;
import java.util.List;
import model.Member;

public class MemberController {
    private final MemberDAO dao = new MemberDAO();

    public List<Member> semua() {
        return dao.getSemuaMember();
    }

    public List<Member> cari(String k) {
        return dao.cariMember(k);
    }

    public boolean tambah(String n, String g, String hp, String a, String t, int p) {
        return dao.tambahMember(n, g, hp, a, t, p);
    }

    public boolean ubah(int id, String n, String g, String hp, String a, String t, int p) {
        return dao.updateMember(id, n, g, hp, a, t, p);
    }

    public boolean hapus(int id) {
        return dao.hapusMember(id);
    }
}
