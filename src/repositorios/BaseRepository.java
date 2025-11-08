package repositorios;

import persistencia.FileManage;

public abstract class BaseRepository {
    protected FileManage fileManage;
    protected String delimiter;

    public BaseRepository(String nameFile, String delimiter){
        this.fileManage = new FileManage(nameFile);
        this.delimiter = delimiter;
    }
}
