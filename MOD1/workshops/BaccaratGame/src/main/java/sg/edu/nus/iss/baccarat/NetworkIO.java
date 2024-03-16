package sg.edu.nus.iss.baccarat;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class NetworkIO {
    private InputStream is;
    private DataInputStream dis;
    private OutputStream os;
    private DataOutputStream dos;

    public NetworkIO(Socket sock) throws IOException {
        is = sock.getInputStream();
        dis = new DataInputStream(is);
        os = sock.getOutputStream();
        dos = new DataOutputStream(os);

    }

    // read from stream
    public <T> T disRead(Class<T> classT) throws IOException {
        if (String.class.equals(classT)) {
            return classT.cast(dis.readUTF());
        } else if (Integer.class.equals(classT)) {
            return classT.cast(Integer.valueOf(dis.readInt()));
        } else if (Double.class.equals(classT)) {
            return classT.cast(Double.valueOf(dis.readDouble()));
        } else if (Boolean.class.equals(classT)) {
            return classT.cast(Boolean.valueOf(dis.readBoolean()));
        }
        return null;
    }

    // write to stream
    public <T> void dosWrite(T data) throws IOException {
        if (data instanceof String) {
            dos.writeUTF((String) data);
        } else if (data instanceof Integer) {
            dos.writeInt((Integer) data);
        } else if (data instanceof Double) {
            dos.writeDouble((Double) data);
        } else if (data instanceof Boolean) {
            dos.writeBoolean((Boolean) data);
        }
        dos.flush();
    }

    // public String readString() throws IOException {
    // return dis.readUTF();
    // }

    // public Integer readInteger() throws IOException {
    // return Integer.valueOf(dis.readInt());
    // }

    // public Double readDouble() throws IOException {
    // return Double.valueOf(dis.readDouble());
    // }

    // public Boolean readBoolean() throws IOException {
    // return Boolean.valueOf(dis.readBoolean());
    // }

    // public void dosWrite(String data) throws IOException {
    // dos.writeUTF(data);
    // dos.flush();
    // }

    // public void dosWrite(Integer data) throws IOException {
    // dos.writeInt(data);
    // dos.flush();
    // }

    // public void dosWrite(Double data) throws IOException {
    // dos.writeDouble(data);
    // dos.flush();
    // }

    // public void dosWrite(Boolean data) throws IOException {
    // dos.writeBoolean(data);
    // dos.flush();
    // }

    // close all streams
    public void close() {
        try {
            dis.close();
            is.close();
            dos.close();
            os.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
