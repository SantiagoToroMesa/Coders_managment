package DataBase;

import java.util.List;

public interface CRUD {
    public Object insert(Object object);
    public List<Object> findall();
    public boolean update(Object object);
    public boolean delete(Object object);

}
