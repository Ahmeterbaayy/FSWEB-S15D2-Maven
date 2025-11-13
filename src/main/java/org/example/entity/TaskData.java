package org.example.entity;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TaskData {
    private Set<Task> annsTasks;
    private Set<Task> bobsTasks;
    private Set<Task> carolsTasks;
    private Set<Task> unassignedTasks;

    public TaskData(Set<Task> annsTasks, Set<Task> bobsTasks, Set<Task> carolsTasks, Set<Task> unassignedTasks) {
        this.annsTasks = annsTasks;
        this.bobsTasks = bobsTasks;
        this.carolsTasks = carolsTasks;
        this.unassignedTasks = unassignedTasks;
    }

    public Set<Task> getTasks(String employee) {
        switch (employee.toLowerCase()) {
            case "ann":
                return annsTasks;
            case "bob":
                return bobsTasks;
            case "carol":
                return carolsTasks;
            case "all":
                return getUnion(List.of(annsTasks, bobsTasks, carolsTasks, unassignedTasks));
            default:
                return new HashSet<>();
        }
    }

    // Set listesini alır ve tüm set değerlerini union ile birleştirir
    public Set<Task> getUnion(List<Set<Task>> taskSets) {
        Set<Task> unionSet = new HashSet<>();
        for (Set<Task> taskSet : taskSets) {
            if (taskSet != null) {
                unionSet.addAll(taskSet);
            }
        }
        return unionSet;
    }

    // İki set alır ve union ile birleştirir
    public Set<Task> getUnion(Set<Task> set1, Set<Task> set2) {
        Set<Task> unionSet = new HashSet<>(set1);
        unionSet.addAll(set2);
        return unionSet;
    }

    // İki set alır ve aralarındaki kesişim kümesini bulur
    public Set<Task> getIntersection(Set<Task> set1, Set<Task> set2) {
        Set<Task> intersectionSet = new HashSet<>(set1);
        intersectionSet.retainAll(set2);
        return intersectionSet;
    }

    // İkinci set içerisindeki verileri ilk set içerisindeki verilerden çıkarır
    public Set<Task> getDifferences(Set<Task> set1, Set<Task> set2) {
        Set<Task> differenceSet = new HashSet<>(set1);
        differenceSet.removeAll(set2);
        return differenceSet;
    }
}
