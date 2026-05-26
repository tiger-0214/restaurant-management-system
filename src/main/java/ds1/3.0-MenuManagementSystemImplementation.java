package ds1;

import ds1.basicDS.Queue;
import ds1.basicDS.LinkedListQueue;
import ds1.basicDS.ListOverLinkedList;
import ds1.basicDS.Sequence;

public class MenuManagementSystemImplementation implements MenuManagementSystem {
    HashTable categories;
    HashTable[] dishes; // Correspond to the category of the index
    Dependency dependencies;
    public MenuManagementSystemImplementation(int numberOfCategories, int maxDishesPerCategory) {
        this.categories=new HashTable(numberOfCategories);
        this.dishes=new HashTable[numberOfCategories];
        this.dependencies=new Dependency();
        for(int i=0;i<numberOfCategories;i++)
            this.dishes[i]=new HashTable(maxDishesPerCategory);
    }

    @Override
    public boolean addCategory(String categoryName) {
        if(categories.isFull())
            return false;
        return categories.add(categoryName);
    }

    @Override
    public boolean hasCategory(String categoryName) {
        if(categories.findIndex(categoryName)==-1) // Not exist such category
            return false;
        return true;
    }

    @Override
    public boolean addDishToCategory(String dishName, String categoryName) {
        int index=categories.findIndex(categoryName);
        if(index==-1) // Not exist such category
            return false;
        if(dishes[index].isFull())
            return false;
        return dishes[index].add(dishName);
    }

    @Override
    public boolean isDishInCategory(String dishName, String categoryName) {
        int index=categories.findIndex(categoryName);
        if(index==-1) // Not exist such category
            return false;
        if(dishes[index].findIndex(dishName)==-1) // Not exist such dish
            return false;
        return true;
    }

    @Override
    public boolean addCategoryDependency(String prerequisiteCategory, String dependentCategory) {
        boolean flag=dependencies.add(prerequisiteCategory, dependentCategory); // Determin whether the dependency already exists
        if(!flag)
            return false;
        if(hasCircularDependencies()){ // Avoid cycle dependency
            removeCategoryDependency(prerequisiteCategory, dependentCategory);
            return false;
        }
        return true;
    }

    @Override
    public boolean hasCategoryDependency(String prerequisiteCategory, String dependentCategory) {
        return dependencies.isExist(prerequisiteCategory, dependentCategory);
    }

    @Override
    public boolean removeCategoryDependency(String prerequisiteCategory, String dependentCategory) {
        return dependencies.remove(prerequisiteCategory, dependentCategory);
    }

    @Override
    public Sequence<String> getCategoryOrder() { // Do TopologySort
        Sequence<String> ans=new ListOverLinkedList<>();
        int n=categories.size;
        int[] inDegree=new int[n];
        boolean[] isVisited=new boolean[n];
        Dnode cur=dependencies.top;
        while(cur!=null){ // Compute the inDegree of categories
            inDegree[categories.findIndex(cur.dependent)]++;
            cur=cur.next;
        }
        for(int i=0;i<n;i++)
            isVisited[i]=false;
        Queue q=new LinkedListQueue(); // Save the categories with inDegree of 0
        for(int i=0;i<n;i++)
            if(inDegree[i]==0){
                q.enqueue(categories.name[i]);
                isVisited[i]=true;
            }
        while(!q.isEmpty()){ // Do until all categories are sorted
            String now=q.dequeue();
            ans.insertRear(now);
            cur=dependencies.top;
            while(cur!=null){ // Decrease the inDegree of categories that are dependent on the current on
                if(cur.prerequisite.compareTo(now)==0)
                    inDegree[categories.findIndex(cur.dependent)]--;
                cur=cur.next;
            }
            for(int i=0;i<n;i++)
                if(inDegree[i]==0&&isVisited[i]==false){
                    q.enqueue(categories.name[i]);
                    isVisited[i]=true;
                }
        }
        return ans;
    }

    @Override
    public boolean hasCircularDependencies() {
        int n=categories.size,i,j;
        boolean[][] isDependent=new boolean[n][n];
        for(i=0;i<n;i++)
            for(j=0;j<n;j++)
                isDependent[i][j]=false;
        Dnode cur=dependencies.top;
        while(cur!=null){ // Create connected components
            i=categories.findIndex(cur.prerequisite);
            j=categories.findIndex(cur.dependent);
            isDependent[i][j]=true;
            for(int k=0;k<n;k++)
                if(isDependent[k][i])
                    isDependent[k][j]=true;
            cur=cur.next;
        }
        for(i=0;i<n-1;i++) // Cycle exists if there is a path from both i -> j and j -> i
            for(j=i+1;j<n;j++)
                if(isDependent[i][j]&&isDependent[j][i])
                    return true;
        return false;
    }

    @Override
    public Set<String> getAllDishesForCategory(String categoryName) {
        Set<String> ans=new SimpleSet<>();
        int index=categories.findIndex(categoryName);
        if(index==-1) // Not exist such category
            return ans;
        int n=dishes[index].size;
        for(int i=0;i<n;i++)
            ans.add(dishes[index].name[i]);
        return ans;
    }

    @Override
    public Sequence<String> generateMenuProposal(String[] selectedCategories) {
        Sequence<String> categoriesSequence=getCategoryOrder();
        Sequence<String> ans=new ListOverLinkedList<>();
        for(int i=0;i<categoriesSequence.length();i++){ // Search the sequence in topologic order
            String s=categoriesSequence.at(i);
            for(int j=0;j<selectedCategories.length;j++)
                if(s.compareTo(selectedCategories[j])==0)
                    ans.insertRear(dishes[categories.findIndex(s)].name[0]);
        }
        if(ans.length()!=selectedCategories.length)
            throw new IllegalStateException("Contains non-exist category names");
        return ans;
    }

    @Override
    public Sequence<Sequence<String>> generateAllPossibleMenuProposals(String[] selectedCategories) {
        Sequence<Sequence<String>> ans=new ListOverLinkedList<>();
        return ans;
    }
}