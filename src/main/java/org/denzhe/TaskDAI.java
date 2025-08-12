package org.denzhe;

import net.lemnik.eodsql.BaseQuery;
import net.lemnik.eodsql.Select;
import net.lemnik.eodsql.Update;

public interface TaskDAI extends BaseQuery {
    @Update("INSERT INTO data(name,status) VALUES (?{1.name},?{1.status})")
    void addTask(TaskDO task);
    @Select("select * from data where ID = ?{1}")
    TaskDO getTask(int ID);

}
