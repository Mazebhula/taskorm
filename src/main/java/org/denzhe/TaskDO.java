package org.denzhe;

import net.lemnik.eodsql.ResultColumn;

public class TaskDO {


    @ResultColumn(value = "ID")
    public int ID;
    @ResultColumn(value = "name")
    public String name;
    @ResultColumn(value = "status")
    public String status;

    public TaskDO() {
    }
    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
