package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    //3.3 Cases 1, 2, 3

    //case 1
    @Test
    public void equals_returns_true_when_same_object() {
    Team t = new Team("test");
    assertEquals(true, t.equals(t));
    }

    //case 2
    @Test
    public void equals_returns_false_when_not_team() 
    {
    Team t = new Team("test");
    assertEquals(false, t.equals("not team"));   
    }

    //case 3
    @Test
    public void equals_returns_true_when_same_name_and_members() {
    Team t1 = new Team("A");
    t1.addMember("X");

    Team t2 = new Team("A");
    t2.addMember("X");

    assertEquals(true, t1.equals(t2));
    }

    @Test
    public void equals_returns_false_when_same_name_diff_members() {
    Team t1 = new Team("A");
    t1.addMember("X");

    Team t2 = new Team("A");
    t2.addMember("Y");

    assertEquals(false, t1.equals(t2));
    }

    @Test
    public void equals_returns_false_when_diff_name() {
    Team t1 = new Team("A");
    t1.addMember("X");

    Team t2 = new Team("B");
    t2.addMember("X");

    assertEquals(false, t1.equals(t2));
    }

    //end of 3.3 cases


    @Test 
    public void hashCode_returns_same_hash_code_for_equal_teams() 
    {
        Team t1 = new Team();
        t1.setName("foo");
        t1.addMember("bar");
        Team t2 = new Team();
        t2.setName("foo");
        t2.addMember("bar");
        assertEquals(t1.hashCode(), t2.hashCode());

    }

    @Test 
    public void hashCode_returns_same_hash_code_for_equal_teams2() 
    {
        // instantiate t as a Team object
        Team t = new Team("test-team");
        int result = t.hashCode();
        int expectedResult = -1226298695;
        assertEquals(expectedResult, result); 
    }




}
