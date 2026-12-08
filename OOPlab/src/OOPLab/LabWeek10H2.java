package OOPLab;
        
interface ArticleScoreBehaviour{
    float articleScore();
}
interface ConferenceScoreBehaviour{
    float conferenceScore();
}
interface ProjectScoreBehaviour{
    float projectScore();
}

abstract class Student{
    int id;
    float mid;
    float fin;
    
    public Student(int id, float mid, float fin){
        this.id=id;
        this.mid=mid;
        this.fin=fin;
    }
    
    abstract float computeTotalScore();
    
    float computeBaseScore(){
        return mid*0.4f + fin*0.6f;
    }
}

class BachelourStudent extends Student implements ProjectScoreBehaviour{
    public BachelourStudent(int id, float mid, float fin) {
        super(id, mid, fin);
    }
    @Override 
    float computeTotalScore(){
        return computeBaseScore() + projectScore();
    }                               
    @Override
    public float projectScore(){
        return 20;
    }
}

class MasterStudent extends Student implements ConferenceScoreBehaviour{
    protected int numberOfConf;
    
    public MasterStudent(int id, float mid, float fin, int numberOfConf){
        super(id, mid ,fin);
        this.numberOfConf=numberOfConf;
    }
    
    @Override
    float computeTotalScore(){
        return computeBaseScore()+conferenceScore();
    }
    @Override
    public float conferenceScore(){
        return numberOfConf*5;
    }
}

class PhDStudent extends MasterStudent implements ArticleScoreBehaviour{
    int numberOfArticles;
    
    public PhDStudent(int id, float mid, float fin,int conf, int numberOfArticles){
        super(id,mid,fin,conf);
        this.numberOfArticles=numberOfArticles;
    }
    @Override
    public float computeTotalScore(){
        return super.computeTotalScore()+articleScore();
    }
    @Override
    public float articleScore(){
        return numberOfArticles*8;
    }
    
}

public class LabWeek10H2 {
    
}
