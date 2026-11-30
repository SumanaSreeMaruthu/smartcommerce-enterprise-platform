import {Component,inject,signal,computed} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {FormsModule} from '@angular/forms';
import {AgGridAngular} from 'ag-grid-angular';
import {AllCommunityModule,ModuleRegistry,themeQuartz,ColDef} from 'ag-grid-community';
ModuleRegistry.registerModules([AllCommunityModule]);
type Item=Record<string,unknown>&{id?:number};
interface Module {name:string;endpoint:string;fields:string[];columns:string[];}
@Component({selector:'app-root',standalone:true,imports:[FormsModule,AgGridAngular],template:`
<div class="layout"><aside><h2>◈ SmartCommerce</h2><p class="eyebrow">ENTERPRISE PLATFORM</p><button [class.active]="tab()==='store'" (click)="tab.set('store');load()">🛍 Storefront</button><button [class.active]="tab()==='checkout'" (click)="tab.set('checkout')">◉ Checkout</button><p class="eyebrow">ADMINISTRATION</p>@for(m of modules;track m.name){<button [class.active]="tab()===m.name" (click)="tab.set(m.name);load()">▦ {{m.name}}</button>}</aside>
<main><header><strong>Commerce Operations</strong><span>Angular 19 · Spring Boot · AG Grid</span></header><div class="content">
@if(tab()==='store'){<h1>Explore products</h1><p>Browse the catalog and add items to your cart.</p><div class="cards">@for(p of rows();track p.id){<article><div class="product-icon">◈</div><h3>{{p['name']}}</h3><p>{{p['description']}}</p><strong>${{p['price']}}</strong><button (click)="cartSku=String(p['name']);tab.set('checkout')">Shop now →</button></article>}</div>}
@else if(tab()==='checkout'){<h1>Checkout</h1><p>Submit an order with an idempotent checkout reference.</p><form (ngSubmit)="checkout()"><label>Customer ID<input [(ngModel)]="customerId" name="customerId" required></label><label>Product SKU<input [(ngModel)]="cartSku" name="sku" required></label><label>Quantity<input type="number" min="1" [(ngModel)]="quantity" name="quantity"></label><label>Total amount<input type="number" min=".01" [(ngModel)]="amount" name="amount"></label><label>Checkout reference<input [(ngModel)]="checkoutKey" name="checkoutKey"></label><button class="primary">Place order</button></form>}
@else{<div class="heading"><div><p class="eyebrow">ADMIN / {{tab()}}</p><h1>{{tab()}}</h1><p>Search, filter and manage business records.</p></div><button class="primary" (click)="showForm.set(true)">+ Add record</button></div><div class="metrics"><div><small>Total records</small><h2>{{rows().length}}</h2></div><div><small>Current module</small><h2>{{tab()}}</h2></div></div><section class="panel"><div class="toolbar"><h2>Records</h2><input placeholder="Search..." [(ngModel)]="search"><button (click)="load()">Refresh</button></div><ag-grid-angular style="height:520px;display:block" [theme]="theme" [rowData]="filtered()" [columnDefs]="columns()" [defaultColDef]="defaults" [pagination]="true" [paginationPageSize]="10" (rowClicked)="selected.set($event.data)"/></section>}
@if(error()){<p class="error">{{error()}}</p>}@if(message()){<p class="success">{{message()}}</p>}
</div></main></div>
@if(showForm()){<div class="overlay"><div class="dialog"><h2>Create {{tab()}} record</h2><form (ngSubmit)="create()">@for(f of current().fields;track f){<label>{{f}}<input [name]="f" [(ngModel)]="form[f]"></label>}<div class="actions"><button type="button" (click)="showForm.set(false)">Cancel</button><button class="primary">Save</button></div></form></div></div>}
@if(selected();as row){<div class="overlay"><div class="dialog"><h2>Record #{{row.id}}</h2>@for(k of current().columns;track k){<p><b>{{k}}:</b> {{row[k]}}</p>}<div class="actions"><button (click)="remove(row)">Delete</button><button (click)="selected.set(null)">Close</button></div></div></div>}
`})
export class AppComponent{
 private http=inject(HttpClient);String=String;
 modules:Module[]=[{name:'Products',endpoint:'/api/v1/products',fields:['name','description','price','category'],columns:['id','name','description','price','category']},{name:'Inventory',endpoint:'/api/v1/stock',fields:['sku','available','reserved'],columns:['id','sku','available','reserved']},{name:'Cart',endpoint:'/api/v1/carts',fields:['customerId','sku','quantity'],columns:['id','customerId','sku','quantity']},{name:'Orders',endpoint:'/api/v1/orders',fields:['customerId','sku','quantity','status'],columns:['id','customerId','sku','quantity','status']},{name:'Payments',endpoint:'/api/v1/payments',fields:['orderId','amount','status','idempotencyKey'],columns:['id','orderId','amount','status','idempotencyKey']}];
 tab=signal('store');rows=signal<Item[]>([]);selected=signal<Item|null>(null);showForm=signal(false);error=signal('');message=signal('');search='';form:Item={};
 customerId='customer-1';cartSku='KB-101';quantity=1;amount=49.99;checkoutKey='checkout-'+Date.now();
 theme=themeQuartz.withParams({accentColor:'#5144d9'});defaults:ColDef={sortable:true,filter:true,floatingFilter:true,flex:1,minWidth:130};
 current=computed(()=>this.modules.find(m=>m.name===this.tab())??this.modules[0]);
 columns=computed<ColDef[]>(()=>this.current().columns.map(field=>({field})));
 filtered=computed(()=>this.rows().filter(row=>Object.values(row).some(v=>String(v??'').toLowerCase().includes(this.search.toLowerCase()))));
 constructor(){this.load();}
 load(){this.error.set('');const module=this.tab()==='store'?this.modules[0]:this.current();this.http.get<Item[]>(module.endpoint).subscribe({next:r=>this.rows.set(r),error:e=>this.error.set('Backend unavailable: '+e.message)});}
 create(){this.http.post(this.current().endpoint,this.form).subscribe({next:()=>{this.showForm.set(false);this.form={};this.load();},error:e=>this.error.set(e.message)});}
 remove(row:Item){if(!row.id||!confirm('Delete record?'))return;this.http.delete(this.current().endpoint+'/'+row.id).subscribe({next:()=>{this.selected.set(null);this.load();},error:e=>this.error.set(e.message)});}
 checkout(){this.http.post('/api/v1/checkout',{customerId:this.customerId,sku:this.cartSku,quantity:this.quantity,amount:this.amount,checkoutKey:this.checkoutKey}).subscribe({next:r=>this.message.set('Order response: '+JSON.stringify(r)),error:e=>this.error.set('Checkout failed: '+e.message)});}
}