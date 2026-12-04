import "fake-indexeddb/auto";
import {beforeEach,describe,it,expect} from "vitest";
import {deleteFood,listFoods,saveFood,listRecords,saveRecord,deleteRecord} from "./storage";
beforeEach(async()=>{const all=await listFoods();await Promise.all(all.map(x=>deleteFood(x.id)));for(const store of ["pantry","recipes","meals","groceries","nutrition","expenses","safety","waste","scans"] as const){const rows=await listRecords<{id:string}>(store);await Promise.all(rows.map(x=>deleteRecord(store,x.id)));}});
describe("local food storage",()=>{
 it("persists and lists foods",async()=>{await saveFood({id:"rice",name:"Rice",createdAt:1});expect(await listFoods()).toEqual([{id:"rice",name:"Rice",createdAt:1}]);});
 it("deletes a food",async()=>{await saveFood({id:"rice",name:"Rice",createdAt:1});await deleteFood("rice");expect(await listFoods()).toEqual([]);});
 it("stores pantry, recipe and meal records in separate persistent stores",async()=>{await saveRecord("pantry",{id:"p1",name:"Rice",quantity:2,unit:"kg"});await saveRecord("recipes",{id:"r1",name:"Khichuri",ingredients:["Rice","Lentils"]});await saveRecord("meals",{id:"m1",date:"2026-12-04",recipeId:"r1"});expect(await listRecords("pantry")).toHaveLength(1);expect((await listRecords<{id:string;name:string}>("recipes"))[0].name).toBe("Khichuri");expect((await listRecords<{id:string;recipeId:string}>("meals"))[0].recipeId).toBe("r1");});
 it("updates an existing record instead of duplicating it",async()=>{await saveRecord("pantry",{id:"p1",name:"Rice",quantity:1});await saveRecord("pantry",{id:"p1",name:"Rice",quantity:3});expect(await listRecords<{id:string;quantity:number}>("pantry")).toEqual([{id:"p1",name:"Rice",quantity:3}]);});
 it("deletes a record",async()=>{await saveRecord("groceries",{id:"g1",name:"Onion"});await deleteRecord("groceries","g1");expect(await listRecords("groceries")).toEqual([]);});
});
